package com.example.pigfarm.auth;

import com.example.pigfarm.common.BusinessException;
import com.example.pigfarm.domain.User;
import com.example.pigfarm.mapper.UserMapper;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class AuthService {
    private final UserMapper userMapper;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    private final Map<String, TokenSession> sessions = new ConcurrentHashMap<>();

    @Value("${app.auth.token-hours:12}")
    private long tokenHours;

    public AuthService(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    public LoginResponse login(LoginRequest request) {
        if (request == null || !StringUtils.hasText(request.getUsername()) || !StringUtils.hasText(request.getPassword())) {
            throw new BusinessException(401, "请输入用户名和密码");
        }
        User user = userMapper.findByUsername(request.getUsername());
        if (user == null || !"ACTIVE".equals(user.getStatus()) || !passwordEncoder.matches(request.getPassword(), user.getPasswordHash())) {
            throw new BusinessException(401, "用户名或密码错误");
        }
        user.setPasswordHash(null);
        String token = UUID.randomUUID().toString().replace("-", "");
        sessions.put(token, new TokenSession(user, LocalDateTime.now().plusHours(tokenHours)));
        return new LoginResponse(token, user);
    }

    public User resolve(String authorization) {
        if (!StringUtils.hasText(authorization) || !authorization.startsWith("Bearer ")) {
            return null;
        }
        String token = authorization.substring("Bearer ".length()).trim();
        TokenSession session = sessions.get(token);
        if (session == null || session.expired()) {
            sessions.remove(token);
            return null;
        }
        return session.getUser();
    }
}
