package com.example.pigfarm.controller;

import com.example.pigfarm.auth.AuthService;
import com.example.pigfarm.auth.CurrentUser;
import com.example.pigfarm.auth.LoginRequest;
import com.example.pigfarm.auth.LoginResponse;
import com.example.pigfarm.common.ApiResponse;
import com.example.pigfarm.domain.User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ApiResponse<LoginResponse> login(@RequestBody LoginRequest request) {
        return ApiResponse.ok(authService.login(request));
    }

    @GetMapping("/me")
    public ApiResponse<User> me() {
        User user = CurrentUser.get();
        if (user != null) {
            user.setPasswordHash(null);
        }
        return ApiResponse.ok(user);
    }
}
