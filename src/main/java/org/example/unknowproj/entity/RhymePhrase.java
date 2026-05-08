package org.example.unknowproj.entity;

import javax.persistence.*;
import java.time.LocalDateTime;

/**
 * 韵脚词组/句子语料实体 — 映射 rhyme_phrase 表
 */
@Entity
@Table(name = "rhyme_phrase")
public class RhymePhrase {

    /** 主键 */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** 词组/短句/句子 */
    @Column(nullable = false, length = 200)
    private String phrase;

    /** 类别：WORD(词组), PHRASE(短句), SENTENCE(句子) */
    @Column(name = "phrase_type", nullable = false, length = 20)
    private String phraseType;

    /** 总字数 */
    @Column(name = "char_count", nullable = false)
    private Integer charCount;

    /** 最后一个汉字 */
    @Column(name = "last_char", nullable = false, length = 1)
    private String lastChar;

    /** 最后一字的带声调拼音 */
    @Column(name = "last_char_pinyin", nullable = false, length = 20)
    private String lastCharPinyin;

    /** 最后一字的韵母 */
    @Column(name = "last_char_final", nullable = false, length = 20)
    private String lastCharFinal;

    /** 最后一字的声调 */
    @Column(name = "last_char_tone", nullable = false)
    private Integer lastCharTone;

    /** 创建时间 */
    @Column(name = "create_time", nullable = false, updatable = false)
    private LocalDateTime createTime;

    @PrePersist
    protected void onCreate() {
        createTime = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getPhrase() { return phrase; }
    public void setPhrase(String phrase) { this.phrase = phrase; }
    public String getPhraseType() { return phraseType; }
    public void setPhraseType(String phraseType) { this.phraseType = phraseType; }
    public Integer getCharCount() { return charCount; }
    public void setCharCount(Integer charCount) { this.charCount = charCount; }
    public String getLastChar() { return lastChar; }
    public void setLastChar(String lastChar) { this.lastChar = lastChar; }
    public String getLastCharPinyin() { return lastCharPinyin; }
    public void setLastCharPinyin(String lastCharPinyin) { this.lastCharPinyin = lastCharPinyin; }
    public String getLastCharFinal() { return lastCharFinal; }
    public void setLastCharFinal(String lastCharFinal) { this.lastCharFinal = lastCharFinal; }
    public Integer getLastCharTone() { return lastCharTone; }
    public void setLastCharTone(Integer lastCharTone) { this.lastCharTone = lastCharTone; }
    public LocalDateTime getCreateTime() { return createTime; }
}
