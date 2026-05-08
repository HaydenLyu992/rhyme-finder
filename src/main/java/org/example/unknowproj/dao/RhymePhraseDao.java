package org.example.unknowproj.dao;

import org.example.unknowproj.entity.RhymePhrase;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 韵脚词组/句子语料 DAO
 */
@Repository
public interface RhymePhraseDao extends JpaRepository<RhymePhrase, Long> {

    /** 根据最后一字列表查找词组 */
    List<RhymePhrase> findByLastCharIn(List<String> lastChars);

    /** 根据韵母和类型查找 */
    @Query("SELECT r FROM RhymePhrase r WHERE r.lastCharFinal = :finalPart AND r.phraseType = :phraseType")
    List<RhymePhrase> findByLastCharFinalAndPhraseType(@Param("finalPart") String finalPart, @Param("phraseType") String phraseType);

    /** 根据韵母、声调、类型查找 */
    @Query("SELECT r FROM RhymePhrase r WHERE r.lastCharFinal = :finalPart AND r.lastCharTone = :tone AND r.phraseType = :phraseType")
    List<RhymePhrase> findByLastCharFinalAndToneAndPhraseType(@Param("finalPart") String finalPart, @Param("tone") Integer tone, @Param("phraseType") String phraseType);
}
