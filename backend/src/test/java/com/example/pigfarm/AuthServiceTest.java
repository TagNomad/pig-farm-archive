package com.example.pigfarm;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.when;

import com.example.pigfarm.auth.AuthService;
import com.example.pigfarm.auth.LoginRequest;
import com.example.pigfarm.common.BusinessException;
import com.example.pigfarm.domain.User;
import com.example.pigfarm.mapper.UserMapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.test.util.ReflectionTestUtils;

class AuthServiceTest {
    private final UserMapper userMapper = Mockito.mock(UserMapper.class);
    private final AuthService authService = new AuthService(userMapper);

    @Test
    void loginReturnsTokenForValidBCryptPassword() {
        ReflectionTestUtils.setField(authService, "tokenHours", 12L);
        User user = new User();
        user.setId(1L);
        user.setUsername("admin");
        user.setRealName("系统管理员");
        user.setRole("ADMIN");
        user.setStatus("ACTIVE");
        user.setPasswordHash(new BCryptPasswordEncoder().encode("123456"));
        when(userMapper.findByUsername("admin")).thenReturn(user);

        LoginRequest request = new LoginRequest();
        request.setUsername("admin");
        request.setPassword("123456");

        assertThat(authService.login(request).getToken()).isNotBlank();
    }

    @Test
    void loginRejectsBadPassword() {
        User user = new User();
        user.setUsername("admin");
        user.setStatus("ACTIVE");
        user.setPasswordHash(new BCryptPasswordEncoder().encode("123456"));
        when(userMapper.findByUsername("admin")).thenReturn(user);

        LoginRequest request = new LoginRequest();
        request.setUsername("admin");
        request.setPassword("bad");

        assertThatThrownBy(() -> authService.login(request)).isInstanceOf(BusinessException.class);
    }
}
