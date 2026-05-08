package org.example.unknowproj.dao;

import org.example.unknowproj.entity.UserFavorite;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 用户收藏 DAO
 */
@Repository
public interface UserFavoriteDao extends JpaRepository<UserFavorite, Long> {

    /** 根据用户ID查找收藏，按时间倒序 */
    List<UserFavorite> findByUserIdOrderByCreateTimeDesc(String userId);

    /** 查找全部收藏 */
    List<UserFavorite> findTop50ByOrderByCreateTimeDesc();

    /** 判断是否已收藏 */
    boolean existsByContentAndUserId(String content, String userId);
}
