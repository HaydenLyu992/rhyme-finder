package org.example.unknowproj.common.util;

import net.sourceforge.pinyin4j.PinyinHelper;
import net.sourceforge.pinyin4j.format.HanyuPinyinOutputFormat;
import net.sourceforge.pinyin4j.format.HanyuPinyinToneType;
import net.sourceforge.pinyin4j.format.HanyuPinyinVCharType;
import net.sourceforge.pinyin4j.format.exception.BadHanyuPinyinOutputFormatCombination;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * 拼音工具类 — 提供汉字转拼音、声母韵母拆分等功能
 */
public class PinyinUtil {

    /** 声母集合（先匹配双字母再单字母） */
    private static final Set<String> INITIAL_SET = new HashSet<>(Arrays.asList(
            "zh", "ch", "sh",
            "b", "p", "m", "f", "d", "t", "n", "l",
            "g", "k", "h", "j", "q", "x",
            "r", "z", "c", "s", "y", "w"
    ));

    private static final HanyuPinyinOutputFormat FORMAT = new HanyuPinyinOutputFormat();

    static {
        FORMAT.setToneType(HanyuPinyinToneType.WITH_TONE_NUMBER);
        FORMAT.setVCharType(HanyuPinyinVCharType.WITH_U_AND_COLON);
    }

    /**
     * 拆分拼音为 [声母, 韵母, 声调]
     * 例："shuo1" → ["sh", "uo", "1"], "a1" → ["", "a", "1"]
     */
    public static String[] splitPinyin(String pinyinWithTone) {
        if (pinyinWithTone == null || pinyinWithTone.isEmpty()) {
            return new String[]{"", "", "5"};
        }
        String toneNum = pinyinWithTone.replaceAll("[^0-9]", "");
        int tone = toneNum.isEmpty() ? 5 : Integer.parseInt(toneNum);
        String raw = pinyinWithTone.replaceAll("[0-9]", "");
        if (raw.isEmpty()) {
            return new String[]{"", "", String.valueOf(tone)};
        }
        for (String init : new String[]{"zh", "ch", "sh"}) {
            if (raw.startsWith(init)) {
                return new String[]{init, raw.substring(init.length()), String.valueOf(tone)};
            }
        }
        String firstChar = raw.substring(0, 1);
        if (INITIAL_SET.contains(firstChar)) {
            return new String[]{firstChar, raw.substring(1), String.valueOf(tone)};
        }
        return new String[]{"", raw, String.valueOf(tone)};
    }

    /**
     * 获取汉字的拼音数组（含数字声调），多音字返回多个
     */
    public static String[] toPinyinArray(char ch) {
        try {
            String[] result = PinyinHelper.toHanyuPinyinStringArray(ch, FORMAT);
            return result != null ? result : new String[0];
        } catch (BadHanyuPinyinOutputFormatCombination e) {
            return new String[0];
        }
    }

    /**
     * 判断字符是否为中文字符
     */
    public static boolean isChineseChar(char ch) {
        return Character.UnicodeScript.of(ch) == Character.UnicodeScript.HAN;
    }
}
