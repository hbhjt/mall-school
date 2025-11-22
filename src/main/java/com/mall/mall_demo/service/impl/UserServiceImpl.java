package com.mall.mall_demo.service.impl;

import com.mall.mall_demo.common.BusinessException;
import com.mall.mall_demo.common.ErrorCode;

import com.mall.mall_demo.dto.UserLoginRequest;
import com.mall.mall_demo.dto.UserRegisterRequest;
import com.mall.mall_demo.entity.User;
import com.mall.mall_demo.mapper.UserMapper;
import com.mall.mall_demo.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void register(UserRegisterRequest request) {
        // 1. 检查用户名是否已存在
        User exist = userMapper.selectByUsername(request.getUsername());
        if (exist != null) {
            throw new BusinessException(ErrorCode.BUSINESS_ERROR, "用户名已存在");
        }

        // 2. 构造 User 对象
        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword())); // 加密
        user.setPhone(request.getPhone());
        user.setEmail(request.getEmail());
        user.setRole(0);   // 默认普通用户
        user.setStatus(1); // 正常

        // 3. 插入数据库
        userMapper.insertUser(user);
    }

    @Override
    public User login(UserLoginRequest request) {
        User user = userMapper.selectByUsername(request.getUsername());
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }
        // 校验密码
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new BusinessException(ErrorCode.BUSINESS_ERROR, "密码错误");
        }

        if (user.getStatus() != null && user.getStatus() == 0) {
            throw new BusinessException(ErrorCode.BUSINESS_ERROR, "账号已被禁用");
        }

        // 这里先简单返回用户信息（生产中一般要生成 token）
        return user;
    }

    @Override
    public User getById(Long id) {
        return userMapper.selectById(id);
    }
}
