package com.cpc.backend.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cpc.backend.dto.LoginRequest;
import com.cpc.backend.dto.LoginResponse;
import com.cpc.backend.dto.RegisterRequest;
import com.cpc.backend.entity.User;

public interface UserService extends IService<User> {
    LoginResponse login(LoginRequest loginRequest);

    void register(RegisterRequest registerRequest);
}
