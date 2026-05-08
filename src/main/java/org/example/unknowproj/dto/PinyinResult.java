package org.example.unknowproj.dto;

/**
 * 拼音分析结果
 */
public class PinyinResult {

    /** 带数字声调拼音，如 hao3 */
    private String pinyin;

    /** 声母 */
    private String initial;

    /** 韵母 */
    private String finalPart;

    /** 声调 1-5 */
    private int tone;

    public PinyinResult() {}

    public PinyinResult(String pinyin, String initial, String finalPart, int tone) {
        this.pinyin = pinyin;
        this.initial = initial;
        this.finalPart = finalPart;
        this.tone = tone;
    }

    public String getPinyin() { return pinyin; }
    public void setPinyin(String pinyin) { this.pinyin = pinyin; }
    public String getInitial() { return initial; }
    public void setInitial(String initial) { this.initial = initial; }
    public String getFinalPart() { return finalPart; }
    public void setFinalPart(String finalPart) { this.finalPart = finalPart; }
    public int getTone() { return tone; }
    public void setTone(int tone) { this.tone = tone; }
}
