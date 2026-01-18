package com.personal.website.controller;

import com.personal.website.common.Result;
import com.personal.website.dto.LoginRequest;
import com.personal.website.dto.LoginResponse;
import com.personal.website.entity.User;
import com.personal.website.security.CurrentUser;
import com.personal.website.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    
    private final AuthService authService;
    
    @PostMapping("/login")
    public Result<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        return Result.success(authService.login(request));
    }
    
    @GetMapping("/profile")
    public Result<User> getProfile(@CurrentUser Long userId) {
        return Result.success(authService.getCurrentUser(userId));
    }
    
    @PostMapping("/logout")
    public Result<Void> logout() {
        return Result.success();
    }
}
