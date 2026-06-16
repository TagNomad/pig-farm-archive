package com.example.pigfarm.auth;

import com.example.pigfarm.domain.User;
import java.time.LocalDateTime;

public class TokenSession {
    private final User user;
    private final LocalDateTime expiresAt;

    public TokenSession(User user, LocalDateTime expiresAt) {
        this.user = user;
        this.expiresAt = expiresAt;
    }

    public User getUser() {
        return user;
    }

    public boolean expired() {
        return LocalDateTime.now().isAfter(expiresAt);
    }
}
