package org.example.unknowproj.service;

import org.example.unknowproj.dto.PinyinResult;

import java.util.List;

/**
 * 拼音服务接口
 */
public interface PinyinService {

    /**
     * 获取汉字的所有拼音分解结果（多音字返回多个）
     */
    List<PinyinResult> getPinyin(char ch);
}
