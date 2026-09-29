package com.saurabh.SmartPay_BackEnd.services.auth;

import com.saurabh.SmartPay_BackEnd.domain.entities.user.User;
import com.saurabh.SmartPay_BackEnd.exception.auth.SessionAuthenticationException;

public interface SessionService {
    void generateNewSession(User user, String refreshToken);

    void validateSession(String refreshToken) throws SessionAuthenticationException;

    void keepSessionAlive(String refreshToken) throws SessionAuthenticationException;

    void cleanupExpiredSessions();

    void deleteAllUserSessions(User user);

    void rotateRefreshToken(String oldRefreshToken, String newRefreshToken) throws SessionAuthenticationException;

    boolean revokeSession(String refreshToken);

    boolean hasActiveSession(User user);

    boolean isSessionValid(User user);
}
