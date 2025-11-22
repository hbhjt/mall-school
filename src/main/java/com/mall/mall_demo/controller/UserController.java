package com.mall.mall_demo.controller;

import com.mall.mall_demo.common.ApiResponse;

import com.mall.mall_demo.dto.UserLoginRequest;
import com.mall.mall_demo.dto.UserRegisterRequest;
import com.mall.mall_demo.entity.User;
import com.mall.mall_demo.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/register")
    public ApiResponse<Void> register(@Valid @RequestBody UserRegisterRequest request) {
        userService.register(request);
        return ApiResponse.success();
    }

    @PostMapping("/login")
    public ApiResponse<User> login(@Valid @RequestBody UserLoginRequest request) {
        User user = userService.login(request);
        return ApiResponse.success(user);
    }

    @GetMapping("/{id}")
    public ApiResponse<User> getById(@PathVariable Long id) {
        User user = userService.getById(id);
        return ApiResponse.success(user);
    }
}
