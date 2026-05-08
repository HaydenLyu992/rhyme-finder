package org.example.unknowproj.service.impl;

import org.example.unknowproj.common.util.PinyinUtil;
import org.example.unknowproj.dto.PinyinResult;
import org.example.unknowproj.service.PinyinService;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * 拼音服务实现
 */
@Service
public class PinyinServiceImpl implements PinyinService {

    @Override
    @Cacheable(value = "rhyme:pinyin", key = "#ch", unless = "#result.isEmpty()")
    public List<PinyinResult> getPinyin(char ch) {
        List<PinyinResult> results = new ArrayList<>();
        String[] pinyinArray = PinyinUtil.toPinyinArray(ch);
        for (String py : pinyinArray) {
            String[] parts = PinyinUtil.splitPinyin(py);
            results.add(new PinyinResult(py, parts[0], parts[1], Integer.parseInt(parts[2])));
        }
        return results;
    }
}
