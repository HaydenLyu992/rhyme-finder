package org.example.unknowproj.dao;

import org.example.unknowproj.entity.UserHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 用户搜索历史 DAO
 */
@Repository
public interface UserHistoryDao extends JpaRepository<UserHistory, Long> {

    /** 根据用户ID查找历史，按时间倒序 */
    List<UserHistory> findByUserIdOrderByCreateTimeDesc(String userId);

    /** 查找最近N条记录 */
    List<UserHistory> findTop20ByOrderByCreateTimeDesc();
}
