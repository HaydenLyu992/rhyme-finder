package org.example.unknowproj.dto;

import java.util.List;

/**
 * 韵脚查询响应
 */
public class RhymeQueryResponse {

    /** 输入文本的拼音分析 */
    private List<InputCharAnalysis> inputAnalysis;

    /** 单押结果 */
    private RhymeGroup singleRhyme;

    /** 双押结果 */
    private RhymeGroup doubleRhyme;

    public List<InputCharAnalysis> getInputAnalysis() { return inputAnalysis; }
    public void setInputAnalysis(List<InputCharAnalysis> inputAnalysis) { this.inputAnalysis = inputAnalysis; }
    public RhymeGroup getSingleRhyme() { return singleRhyme; }
    public void setSingleRhyme(RhymeGroup singleRhyme) { this.singleRhyme = singleRhyme; }
    public RhymeGroup getDoubleRhyme() { return doubleRhyme; }
    public void setDoubleRhyme(RhymeGroup doubleRhyme) { this.doubleRhyme = doubleRhyme; }

    /**
     * 输入字符拼音分析
     */
    public static class InputCharAnalysis {
        /** 汉字 */
        private String chineseChar;
        /** 拼音列表（多音字多个） */
        private List<PinyinResult> pinyinList;

        public String getChineseChar() { return chineseChar; }
        public void setChineseChar(String chineseChar) { this.chineseChar = chineseChar; }
        public List<PinyinResult> getPinyinList() { return pinyinList; }
        public void setPinyinList(List<PinyinResult> pinyinList) { this.pinyinList = pinyinList; }
    }

    /**
     * 韵脚分组结果
     */
    public static class RhymeGroup {
        /** 单字列表 */
        private List<String> characters;
        /** 词组列表 */
        private List<String> words;
        /** 短语列表 */
        private List<String> phrases;
        /** 句子列表 */
        private List<String> sentences;

        public List<String> getCharacters() { return characters; }
        public void setCharacters(List<String> characters) { this.characters = characters; }
        public List<String> getWords() { return words; }
        public void setWords(List<String> words) { this.words = words; }
        public List<String> getPhrases() { return phrases; }
        public void setPhrases(List<String> phrases) { this.phrases = phrases; }
        public List<String> getSentences() { return sentences; }
        public void setSentences(List<String> sentences) { this.sentences = sentences; }
    }
}
