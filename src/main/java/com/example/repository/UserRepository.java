package com.example.repository;

import com.example.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // 根据邮箱查询用户
    Optional<User> findByEmail(String email);

    // 根据姓名模糊查询
    List<User> findByNameContaining(String name);

    // 查询最近7天注册的用户
    @Query("SELECT u FROM User u WHERE u.createTime >= :startTime")
    List<User> findRecentUsers(@Param("startTime") LocalDateTime startTime);

    // 查询某个时间段注册的用户
    List<User> findByCreateTimeBetween(LocalDateTime startTime, LocalDateTime endTime);
}