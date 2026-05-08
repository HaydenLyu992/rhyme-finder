package org.example.unknowproj.entity;

import javax.persistence.*;
import java.time.LocalDateTime;

/**
 * 用户收藏实体 — 映射 t_user_favorite 表
 */
@Entity
@Table(name = "t_user_favorite")
public class UserFavorite {

    /** 主键 */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** 用户标识（预留） */
    @Column(name = "user_id", length = 50)
    private String userId;

    /** 收藏内容 */
    @Column(name = "content", nullable = false, length = 200)
    private String content;

    /** 内容类型：WORD/PHRASE/SENTENCE */
    @Column(name = "content_type", length = 20)
    private String contentType;

    /** 来源搜索文本 */
    @Column(name = "source_text", length = 100)
    private String sourceText;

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
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public String getContentType() { return contentType; }
    public void setContentType(String contentType) { this.contentType = contentType; }
    public String getSourceText() { return sourceText; }
    public void setSourceText(String sourceText) { this.sourceText = sourceText; }
    public LocalDateTime getCreateTime() { return createTime; }
}
