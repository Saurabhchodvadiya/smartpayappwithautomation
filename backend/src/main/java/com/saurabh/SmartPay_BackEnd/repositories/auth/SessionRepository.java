package com.saurabh.SmartPay_BackEnd.repositories.auth;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.saurabh.SmartPay_BackEnd.domain.entities.auth.SessionEntity;
import com.saurabh.SmartPay_BackEnd.domain.entities.user.User;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface SessionRepository extends JpaRepository<SessionEntity, Long> {
    List<SessionEntity> findByUser(User user);
    Optional<SessionEntity> findByRefreshToken(String refreshToken);

    @Query("SELECT s FROM SessionEntity s WHERE s.lastUsedAt < :expiryThreshold")
    List<SessionEntity> findExpiredSessions(@Param("expiryThreshold") LocalDateTime expiryThreshold);

    void deleteByUser(User user);
}
