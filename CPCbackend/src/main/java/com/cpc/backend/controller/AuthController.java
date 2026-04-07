package com.cpc.backend.controller;

import com.cpc.backend.common.Result;
import com.cpc.backend.dto.LoginRequest;
import com.cpc.backend.dto.LoginResponse;
import com.cpc.backend.dto.RegisterRequest;
import com.cpc.backend.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "身份认证")
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final UserService userService;

    @Operation(summary = "用户登录")
    @PostMapping("/login")
    public Result<LoginResponse> login(@RequestBody LoginRequest loginRequest) {
        return Result.success(userService.login(loginRequest));
    }

    @Operation(summary = "用户注册")
    @PostMapping("/register")
    public Result<String> register(@RequestBody RegisterRequest registerRequest) {
        userService.register(registerRequest);
        return Result.success("注册成功");
    }
}
