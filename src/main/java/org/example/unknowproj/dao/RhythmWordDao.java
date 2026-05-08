package org.example.unknowproj.dao;

import org.example.unknowproj.entity.RhythmWord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 韵脚字典 DAO
 */
@Repository
public interface RhythmWordDao extends JpaRepository<RhythmWord, Long> {

    /** 根据汉字查找所有拼音 */
    List<RhythmWord> findByChineseChar(String chineseChar);

    /** 根据韵母查找所有不重复汉字 */
    @Query("SELECT DISTINCT r.chineseChar FROM RhythmWord r WHERE r.finalPart = :finalPart")
    List<String> findDistinctChineseCharByFinalPart(@Param("finalPart") String finalPart);

    /** 根据韵母和声调查找所有不重复汉字 */
    @Query("SELECT DISTINCT r.chineseChar FROM RhythmWord r WHERE r.finalPart = :finalPart AND r.tone = :tone")
    List<String> findDistinctChineseCharByFinalPartAndTone(@Param("finalPart") String finalPart, @Param("tone") Integer tone);

    /** 根据韵母查找完整记录 */
    List<RhythmWord> findByFinalPart(String finalPart);
}
