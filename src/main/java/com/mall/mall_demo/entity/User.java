package com.mall.mall_demo.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class User {

    private Long id;
    private String username;
    private String password;
    private String phone;
    private String email;

    /**
     * 角色：0-普通用户 1-商家 2-管理员
     */
    private Integer role;

    /**
     * 状态：1-正常 0-禁用
     */
    private Integer status;

    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
