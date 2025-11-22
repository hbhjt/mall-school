package com.mall.mall_demo.common;

import lombok.Getter;

@Getter
public enum ErrorCode {

    SUCCESS(0, "success"),

    // 通用错误
    PARAM_ERROR(4001, "参数错误"),
    UNAUTHORIZED(4002, "未登录"),
    FORBIDDEN(4003, "无权限"),
    NOT_FOUND(4004, "资源不存在"),
    BUSINESS_ERROR(4500, "业务异常"),
    SYSTEM_ERROR(5000, "系统异常");

    private final int code;
    private final String msg;

    ErrorCode(int code, String msg) {
        this.code = code;
        this.msg = msg;
    }
}
