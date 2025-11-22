package com.mall.mall_demo.service;

import com.mall.mall_demo.dto.UserLoginRequest;
import com.mall.mall_demo.dto.UserRegisterRequest;
import com.mall.mall_demo.entity.User;

public interface UserService {

    void register(UserRegisterRequest request);

    User login(UserLoginRequest request);

    User getById(Long id);
}
