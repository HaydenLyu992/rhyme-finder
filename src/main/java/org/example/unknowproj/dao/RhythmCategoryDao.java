package org.example.unknowproj.dao;

import org.example.unknowproj.entity.RhythmCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 韵脚分类 DAO
 */
@Repository
public interface RhythmCategoryDao extends JpaRepository<RhythmCategory, Long> {

    /** 根据韵母查找分类 */
    RhythmCategory findByFinalPart(String finalPart);

    /** 根据分类名查找 */
    List<RhythmCategory> findByCategoryName(String categoryName);
}
