package org.example.unknowproj.common;

/**
 * 系统常量
 */
public final class Constants {

    private Constants() {}

    /** 最大输入中文字符数 */
    public static final int MAX_INPUT_CHARS = 20;

    /** 默认缓存过期时间(秒) */
    public static final long CACHE_TTL_HOUR = 3600L;

    /** 单押缓存前缀 */
    public static final String CACHE_SINGLE_RHYME = "rhyme:single:";

    /** 双押缓存前缀 */
    public static final String CACHE_DOUBLE_RHYME = "rhyme:double:";

    /** 拼音缓存前缀 */
    public static final String CACHE_PINYIN = "rhyme:pinyin:";

    /** 查询类型：全部 */
    public static final String TYPE_ALL = "all";

    /** 查询类型：单押 */
    public static final String TYPE_SINGLE = "single";

    /** 查询类型：双押 */
    public static final String TYPE_DOUBLE = "double";

    /** 词组类型：词组 */
    public static final String PHRASE_TYPE_WORD = "WORD";

    /** 词组类型：短句 */
    public static final String PHRASE_TYPE_PHRASE = "PHRASE";

    /** 词组类型：句子 */
    public static final String PHRASE_TYPE_SENTENCE = "SENTENCE";
}
