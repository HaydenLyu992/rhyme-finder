package org.example.unknowproj.service.impl;

import org.example.unknowproj.common.Constants;
import org.example.unknowproj.common.ResultCode;
import org.example.unknowproj.common.util.PinyinUtil;
import org.example.unknowproj.dao.RhymePhraseDao;
import org.example.unknowproj.dao.RhythmWordDao;
import org.example.unknowproj.dto.PinyinResult;
import org.example.unknowproj.dto.RhymeQueryResponse;
import org.example.unknowproj.dto.RhymeQueryResponse.InputCharAnalysis;
import org.example.unknowproj.dto.RhymeQueryResponse.RhymeGroup;
import org.example.unknowproj.entity.RhymePhrase;
import org.example.unknowproj.common.exception.BusinessException;
import org.example.unknowproj.service.PinyinService;
import org.example.unknowproj.service.RhymeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.*;

/**
 * 韵脚匹配服务实现 — 核心算法
 */
@Service
public class RhymeServiceImpl implements RhymeService {

    @Autowired
    private RhythmWordDao rhythmWordDao;

    @Autowired
    private RhymePhraseDao rhymePhraseDao;

    @Autowired
    private PinyinService pinyinService;

    @Override
    public RhymeQueryResponse findRhymes(String text, String type) {
        List<Character> chars = extractChineseChars(text);
        if (chars.isEmpty()) {
            throw new BusinessException(ResultCode.NO_CHINESE_CHAR);
        }

        // 分析每个输入字的拼音
        List<InputCharAnalysis> inputAnalysis = new ArrayList<>();
        Set<String> allFinals = new LinkedHashSet<>();
        Map<String, Set<Integer>> finalToneMap = new LinkedHashMap<>();

        for (Character ch : chars) {
            List<PinyinResult> pinyinList = pinyinService.getPinyin(ch);
            InputCharAnalysis analysis = new InputCharAnalysis();
            analysis.setChineseChar(String.valueOf(ch));
            analysis.setPinyinList(pinyinList);
            inputAnalysis.add(analysis);

            for (PinyinResult pr : pinyinList) {
                if (!pr.getFinalPart().isEmpty()) {
                    allFinals.add(pr.getFinalPart());
                    finalToneMap.computeIfAbsent(pr.getFinalPart(), k -> new HashSet<>()).add(pr.getTone());
                }
            }
        }

        // 构建响应
        RhymeQueryResponse response = new RhymeQueryResponse();
        response.setInputAnalysis(inputAnalysis);
        List<String> finalList = new ArrayList<>(allFinals);

        // 单押：韵母相同
        if (Constants.TYPE_ALL.equals(type) || Constants.TYPE_SINGLE.equals(type)) {
            response.setSingleRhyme(buildRhymeGroup(finalList, null));
        }

        // 双押：韵母+声调相同
        if (Constants.TYPE_ALL.equals(type) || Constants.TYPE_DOUBLE.equals(type)) {
            RhymeGroup doubleGroup = new RhymeGroup();
            doubleGroup.setCharacters(new ArrayList<>());
            doubleGroup.setWords(new ArrayList<>());
            doubleGroup.setPhrases(new ArrayList<>());
            doubleGroup.setSentences(new ArrayList<>());

            Set<String> seenDoubleChars = new LinkedHashSet<>();
            for (Map.Entry<String, Set<Integer>> entry : finalToneMap.entrySet()) {
                String fp = entry.getKey();
                for (Integer tone : entry.getValue()) {
                    List<String> matchChars = findDoubleRhymeCharacters(fp, tone);
                    for (String mc : matchChars) {
                        if (seenDoubleChars.add(mc)) {
                            doubleGroup.getCharacters().add(mc);
                        }
                    }
                }
            }
            doubleGroup.setCharacters(limitList(doubleGroup.getCharacters(), 100));

            if (!doubleGroup.getCharacters().isEmpty()) {
                List<RhymePhrase> allPhrases = rhymePhraseDao.findByLastCharIn(new ArrayList<>(new HashSet<>(doubleGroup.getCharacters())));
                categorizePhrases(allPhrases, doubleGroup);
                limitRhymeGroup(doubleGroup);
            }
            response.setDoubleRhyme(doubleGroup);
        }

        return response;
    }

    private RhymeGroup buildRhymeGroup(List<String> finals, Integer tone) {
        RhymeGroup group = new RhymeGroup();
        group.setCharacters(new ArrayList<>());
        group.setWords(new ArrayList<>());
        group.setPhrases(new ArrayList<>());
        group.setSentences(new ArrayList<>());

        Set<String> seenChars = new LinkedHashSet<>();
        for (String fp : finals) {
            List<String> matchChars = tone == null
                    ? findSingleRhymeCharacters(fp)
                    : findDoubleRhymeCharacters(fp, tone);
            for (String mc : matchChars) {
                if (seenChars.add(mc)) {
                    group.getCharacters().add(mc);
                }
            }
        }
        group.setCharacters(limitList(group.getCharacters(), 100));

        if (!group.getCharacters().isEmpty()) {
            List<RhymePhrase> allPhrases = rhymePhraseDao.findByLastCharIn(new ArrayList<>(group.getCharacters()));
            categorizePhrases(allPhrases, group);
            limitRhymeGroup(group);
        }
        return group;
    }

    private void categorizePhrases(List<RhymePhrase> phrases, RhymeGroup group) {
        Set<String> seenWords = new LinkedHashSet<>();
        Set<String> seenPhrases = new LinkedHashSet<>();
        Set<String> seenSentences = new LinkedHashSet<>();
        for (RhymePhrase rp : phrases) {
            String phrase = rp.getPhrase();
            switch (rp.getPhraseType()) {
                case Constants.PHRASE_TYPE_WORD:
                    if (seenWords.add(phrase)) group.getWords().add(phrase);
                    break;
                case Constants.PHRASE_TYPE_PHRASE:
                    if (seenPhrases.add(phrase)) group.getPhrases().add(phrase);
                    break;
                case Constants.PHRASE_TYPE_SENTENCE:
                    if (seenSentences.add(phrase)) group.getSentences().add(phrase);
                    break;
            }
        }
    }

    private void limitRhymeGroup(RhymeGroup group) {
        group.setCharacters(limitList(group.getCharacters(), 100));
        group.setWords(limitList(group.getWords(), 50));
        group.setPhrases(limitList(group.getPhrases(), 50));
        group.setSentences(limitList(group.getSentences(), 50));
    }

    private List<String> limitList(List<String> list, int max) {
        return list.size() > max ? list.subList(0, max) : list;
    }

    @Cacheable(value = "rhyme:single", key = "#finalPart", unless = "#result.isEmpty()")
    public List<String> findSingleRhymeCharacters(String finalPart) {
        return rhythmWordDao.findDistinctChineseCharByFinalPart(finalPart);
    }

    @Cacheable(value = "rhyme:double", key = "#finalPart + ':' + #tone", unless = "#result.isEmpty()")
    public List<String> findDoubleRhymeCharacters(String finalPart, int tone) {
        return rhythmWordDao.findDistinctChineseCharByFinalPartAndTone(finalPart, tone);
    }

    private List<Character> extractChineseChars(String text) {
        if (text == null || text.trim().isEmpty()) {
            throw new BusinessException(ResultCode.EMPTY_INPUT);
        }
        List<Character> chars = new ArrayList<>();
        Set<Character> seen = new LinkedHashSet<>();
        for (char ch : text.toCharArray()) {
            if (PinyinUtil.isChineseChar(ch) && seen.add(ch)) {
                if (chars.size() >= Constants.MAX_INPUT_CHARS) break;
                chars.add(ch);
            }
        }
        return chars;
    }
}
