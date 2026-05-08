package org.example.unknowproj.service;

import org.example.unknowproj.dto.RhymeQueryResponse;

/**
 * 韵脚匹配服务接口
 */
public interface RhymeService {

    /**
     * 韵脚查找核心方法
     *
     * @param text 输入文本
     * @param type 查询类型 all/single/double
     * @return 韵脚查询结果
     */
    RhymeQueryResponse findRhymes(String text, String type);
}
