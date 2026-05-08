package org.example.unknowproj.dto;

import javax.validation.constraints.NotEmpty;

/**
 * 韵脚查询请求
 */
public class RhymeQueryRequest {

    /** 输入文本 */
    @NotEmpty(message = "输入文本不能为空")
    private String text;

    /** 查询类型：all/single/double，默认all */
    private String type = "all";

    public String getText() { return text; }
    public void setText(String text) { this.text = text; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
}
