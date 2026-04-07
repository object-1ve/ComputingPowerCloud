package com.cpc.backend.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cpc.backend.dto.LoginRequest;
import com.cpc.backend.dto.LoginResponse;
import com.cpc.backend.dto.RegisterRequest;
import com.cpc.backend.entity.User;
import com.cpc.backend.mapper.UserMapper;
import com.cpc.backend.service.UserService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.util.UUID;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Override
    public LoginResponse login(LoginRequest loginRequest) {
        User user = this.getOne(new LambdaQueryWrapper<User>()
                .eq(User::getUsername, loginRequest.getUsername()));
        
        if (user == null || !user.getPassword().equals(loginRequest.getPassword())) {
            throw new RuntimeException("用户名或密码错误");
        }
        
        if (user.getStatus() == 0) {
            throw new RuntimeException("该账户已被禁用");
        }
        
        return LoginResponse.builder()
                .id(user.getId())
                .username(user.getUsername())
                .token(UUID.randomUUID().toString()) // 简易模拟 Token
                .build();
    }

    @Override
    public void register(RegisterRequest registerRequest) {
        // 1. 校验必填项
        if (!StringUtils.hasText(registerRequest.getUsername()) || !StringUtils.hasText(registerRequest.getPassword())) {
            throw new RuntimeException("用户名或密码不能为空");
        }

        // 2. 校验用户名是否已存在
        long count = this.count(new LambdaQueryWrapper<User>()
                .eq(User::getUsername, registerRequest.getUsername()));
        if (count > 0) {
            throw new RuntimeException("该用户名已被占用");
        }

        // 3. 校验邮箱或手机号是否已存在
        if (StringUtils.hasText(registerRequest.getEmail())) {
            if (this.count(new LambdaQueryWrapper<User>().eq(User::getEmail, registerRequest.getEmail())) > 0) {
                throw new RuntimeException("该邮箱已被注册");
            }
        }
        if (StringUtils.hasText(registerRequest.getPhone())) {
            if (this.count(new LambdaQueryWrapper<User>().eq(User::getPhone, registerRequest.getPhone())) > 0) {
                throw new RuntimeException("该手机号已被注册");
            }
        }

        // 4. 保存用户
        User user = new User();
        user.setUsername(registerRequest.getUsername());
        user.setPassword(registerRequest.getPassword()); // 实际项目中应加密存储
        user.setEmail(registerRequest.getEmail());
        user.setPhone(registerRequest.getPhone());
        user.setBalance(BigDecimal.ZERO);
        user.setStatus(1); // 默认启用
        this.save(user);
    }
}
