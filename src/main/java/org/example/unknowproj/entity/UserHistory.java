package org.example.unknowproj.entity;

import javax.persistence.*;
import java.time.LocalDateTime;

/**
 * 用户搜索历史实体 — 映射 t_user_history 表
 */
@Entity
@Table(name = "t_user_history")
public class UserHistory {

    /** 主键 */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** 用户标识（预留） */
    @Column(name = "user_id", length = 50)
    private String userId;

    /** 搜索文本 */
    @Column(name = "search_text", nullable = false, length = 100)
    private String searchText;

    /** 查询类型：all/single/double */
    @Column(name = "query_type", length = 10)
    private String queryType;

    /** 创建时间 */
    @Column(name = "create_time", nullable = false, updatable = false)
    private LocalDateTime createTime;

    @PrePersist
    protected void onCreate() {
        createTime = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }
    public String getSearchText() { return searchText; }
    public void setSearchText(String searchText) { this.searchText = searchText; }
    public String getQueryType() { return queryType; }
    public void setQueryType(String queryType) { this.queryType = queryType; }
    public LocalDateTime getCreateTime() { return createTime; }
}
