package org.example.unknowproj.entity;

import javax.persistence.*;
import java.time.LocalDateTime;

/**
 * 韵脚字典实体 — 映射 t_rhythm_word 表
 */
@Entity
@Table(name = "t_rhythm_word")
public class RhythmWord {

    /** 主键 */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** 汉字 */
    @Column(name = "chinese_char", nullable = false, length = 1)
    private String chineseChar;

    /** 带声调数字的完整拼音，如 hao3 */
    @Column(nullable = false, length = 20)
    private String pinyin;

    /** 声母（零声母为空字符串） */
    @Column(length = 10)
    private String initial;

    /** 韵母（不含声调数字） */
    @Column(name = "final_part", nullable = false, length = 20)
    private String finalPart;

    /** 声调 1-5（5为轻声） */
    @Column(nullable = false)
    private Integer tone;

    /** 创建时间 */
    @Column(name = "create_time", nullable = false, updatable = false)
    private LocalDateTime createTime;

    /** 更新时间 */
    @Column(name = "update_time", nullable = false)
    private LocalDateTime updateTime;

    @PrePersist
    protected void onCreate() {
        createTime = LocalDateTime.now();
        updateTime = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updateTime = LocalDateTime.now();
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getChineseChar() { return chineseChar; }
    public void setChineseChar(String chineseChar) { this.chineseChar = chineseChar; }
    public String getPinyin() { return pinyin; }
    public void setPinyin(String pinyin) { this.pinyin = pinyin; }
    public String getInitial() { return initial; }
    public void setInitial(String initial) { this.initial = initial; }
    public String getFinalPart() { return finalPart; }
    public void setFinalPart(String finalPart) { this.finalPart = finalPart; }
    public Integer getTone() { return tone; }
    public void setTone(Integer tone) { this.tone = tone; }
    public LocalDateTime getCreateTime() { return createTime; }
    public LocalDateTime getUpdateTime() { return updateTime; }
}
