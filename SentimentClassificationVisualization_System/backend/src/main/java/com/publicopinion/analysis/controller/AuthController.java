package com.publicopinion.analysis.controller;

import com.publicopinion.analysis.dto.*;
import com.publicopinion.analysis.entity.SysUser;
import com.publicopinion.analysis.security.TokenStore;
import com.publicopinion.analysis.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;
    private final TokenStore tokenStore;

    public AuthController(AuthService authService, TokenStore tokenStore) {
        this.authService = authService;
        this.tokenStore = tokenStore;
    }

    @PostMapping("/register")
    public ApiResponse<SysUser> register(@Valid @RequestBody RegisterRequest request) {
        return ApiResponse.ok(authService.register(request));
    }

    @PostMapping("/login")
    public ApiResponse<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        return ApiResponse.ok(authService.login(request));
    }

    @PostMapping("/logout")
    public ApiResponse<Void> logout(@RequestHeader(value = "Authorization", required = false) String token) {
        if (token != null) {
            tokenStore.remove(token.replace("Bearer ", ""));
        }
        return ApiResponse.ok(null);
    }
}
