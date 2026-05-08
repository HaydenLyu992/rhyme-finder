package org.example.unknowproj.entity;

import javax.persistence.*;
import java.time.LocalDateTime;

/**
 * 韵脚分类实体 — 映射 t_rhythm_category 表
 */
@Entity
@Table(name = "t_rhythm_category")
public class RhythmCategory {

    /** 主键 */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** 韵母 */
    @Column(name = "final_part", nullable = false, length = 20)
    private String finalPart;

    /** 分类名称，如"发花辙" */
    @Column(name = "category_name", nullable = false, length = 50)
    private String categoryName;

    /** 分类描述 */
    @Column(name = "category_desc", length = 200)
    private String categoryDesc;

    /** 创建时间 */
    @Column(name = "create_time", nullable = false, updatable = false)
    private LocalDateTime createTime;

    @PrePersist
    protected void onCreate() {
        createTime = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getFinalPart() { return finalPart; }
    public void setFinalPart(String finalPart) { this.finalPart = finalPart; }
    public String getCategoryName() { return categoryName; }
    public void setCategoryName(String categoryName) { this.categoryName = categoryName; }
    public String getCategoryDesc() { return categoryDesc; }
    public void setCategoryDesc(String categoryDesc) { this.categoryDesc = categoryDesc; }
    public LocalDateTime getCreateTime() { return createTime; }
}
