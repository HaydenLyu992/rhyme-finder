package org.example.unknowproj;

import net.sourceforge.pinyin4j.PinyinHelper;
import net.sourceforge.pinyin4j.format.HanyuPinyinOutputFormat;
import net.sourceforge.pinyin4j.format.HanyuPinyinToneType;
import net.sourceforge.pinyin4j.format.HanyuPinyinVCharType;
import net.sourceforge.pinyin4j.format.exception.BadHanyuPinyinOutputFormatCombination;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * 种子数据生成器 — 遍历常用汉字，生成 PostgreSQL INSERT 语句
 */
public class SeedDataGenerator {

    private static final Set<String> INITIAL_SET = new HashSet<>(Arrays.asList(
            "zh", "ch", "sh", "b", "p", "m", "f", "d", "t", "n", "l",
            "g", "k", "h", "j", "q", "x", "r", "z", "c", "s", "y", "w"
    ));

    private static final HanyuPinyinOutputFormat FORMAT = new HanyuPinyinOutputFormat();

    static {
        FORMAT.setToneType(HanyuPinyinToneType.WITH_TONE_NUMBER);
        FORMAT.setVCharType(HanyuPinyinVCharType.WITH_U_AND_COLON);
    }

    public static void main(String[] args) throws IOException {
        String outputPath = args.length > 0 ? args[0] : "sql/seed.sql";
        try (PrintWriter pw = new PrintWriter(new FileWriter(outputPath))) {
            pw.println("-- 汉字拼音种子数据（3500常用字）");
            pw.println("-- 自动生成，请勿手动修改");
            pw.println();

            // 3500 常用汉字
            String chars = "的一是在不了有和人这中大为上个国我以要他时来用们生到作地于出就分对成会可主发年动同工也能下过子说产种面而方后多定行学法所民得经十三之进着等部度家电力里如水化高自二理起小物现实加量都两体制机当使点从业本去把性好应开它合还因由其些然前外天政四日那社义事平形相全表间样与关各重新线内数正心反你明看原又么利比或但质气第向道命此变条只没结解问意建月公无系军很情者最立代想已通并提直题党程展五果料象员革位入常文总次品式活设及管特件长求老头基资边流路级少图山统接知较将组见计别她手角期根论运农指几九区强放决西被干做必战先回则任取据处队南给色光门即保治北造百规热领七海口东导器压志世金增争济阶油思术极交受联什认六共权收证改清己美再采转更单风切打白教速花带安场身车例真务具万每目至达走积示议声报斗完类八离华名确才科张信马节话米整空元况今集温传土许步群广石记需段研界拉林律叫且究观越织装影算低持音众书布复容儿须际商非验连断深难近矿千周委素技备半办青省列习响约支般史感劳便团往酸历市克何除消构府称太准精值号率族维划选标写存候毛亲快效斯院查江型眼王按格养易置派层片始却专状育厂京识适属圆包火住调满县局照参红细引听该铁价严龙飞";

            pw.println("-- t_rhythm_word 表数据");
            int count = 0;
            for (char ch : chars.toCharArray()) {
                String[] pinyinArray = toPinyinArray(ch);
                for (String py : pinyinArray) {
                    String[] parts = splitPinyin(py);
                    pw.printf("INSERT INTO t_rhythm_word (chinese_char, pinyin, initial, final_part, tone) VALUES ('%s', '%s', '%s', '%s', %s);%n",
                            ch, py, parts[0], parts[1], parts[2]);
                    count++;
                }
            }
            pw.printf("-- 共 %d 条汉字拼音记录%n", count);

            // 词组/短语/句子种子数据
            pw.println();
            pw.println("-- rhyme_phrase 表种子数据");
            String[][] phrases = {
                    {"WORD", "你好"}, {"WORD", "希望"}, {"WORD", "力量"}, {"WORD", "骄傲"}, {"WORD", "奔跑"},
                    {"WORD", "微笑"}, {"WORD", "美好"}, {"WORD", "今天"}, {"WORD", "明天"}, {"WORD", "永远"},
                    {"WORD", "勇敢"}, {"WORD", "坚强"}, {"WORD", "梦想"}, {"WORD", "方向"}, {"WORD", "光芒"},
                    {"WORD", "舞台"}, {"WORD", "节奏"}, {"WORD", "嘻哈"}, {"WORD", "自由"}, {"WORD", "街头"},
                    {"WORD", "兄弟"}, {"WORD", "热烈"}, {"WORD", "沸腾"}, {"WORD", "音乐"}, {"WORD", "风雨"},
                    {"WORD", "继续"}, {"WORD", "感觉"}, {"WORD", "精彩"}, {"WORD", "燃烧"}, {"WORD", "追逐"},
                    {"PHRASE", "找到方向"}, {"PHRASE", "勇敢前行"}, {"PHRASE", "永不放弃"}, {"PHRASE", "坚持到底"},
                    {"PHRASE", "相信自己"}, {"PHRASE", "心中的火"}, {"PHRASE", "在这舞台"}, {"PHRASE", "跟着节奏"},
                    {"PHRASE", "追逐梦想"}, {"PHRASE", "燃烧青春"}, {"PHRASE", "说唱人生"}, {"PHRASE", "街头故事"},
                    {"SENTENCE", "永不放弃我的梦想"}, {"SENTENCE", "在这街头唱出希望"}, {"SENTENCE", "跟着节奏找到方向"},
                    {"SENTENCE", "我的声音响彻天空"}, {"SENTENCE", "勇敢迈出每一步前方"}, {"SENTENCE", "用韵律点燃心中渴望"},
            };

            for (String[] row : phrases) {
                String type = row[0];
                String phrase = row[1];
                String lastChar = phrase.substring(phrase.length() - 1);
                String[] pyArray = toPinyinArray(lastChar.charAt(0));
                if (pyArray.length == 0) continue;
                String lastPinyin = pyArray[0];
                String[] parts = splitPinyin(lastPinyin);
                int charCount = phrase.length();

                pw.printf("INSERT INTO rhyme_phrase (phrase, phrase_type, char_count, last_char, last_char_pinyin, last_char_final, last_char_tone) VALUES ('%s', '%s', %d, '%s', '%s', '%s', %s);%n",
                        phrase, type, charCount, lastChar, lastPinyin, parts[1], parts[2]);
            }

            pw.println();
            pw.println("-- 种子数据生成完毕");
        }
        System.out.println("Seed data written to: " + outputPath);
    }

    private static String[] toPinyinArray(char ch) {
        try {
            String[] result = PinyinHelper.toHanyuPinyinStringArray(ch, FORMAT);
            return result != null ? result : new String[0];
        } catch (BadHanyuPinyinOutputFormatCombination e) {
            return new String[0];
        }
    }

    private static String[] splitPinyin(String pinyinWithTone) {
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
}
