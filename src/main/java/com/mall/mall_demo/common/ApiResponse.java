package com.mall.mall_demo.common;

import lombok.Data;

/**
 * 统一返回结果封装
 */
@Data
public class ApiResponse<T> {

    /**
     * 业务状态码：0 表示成功，其他表示失败
     */
    private Integer code;

    /**
     * 提示信息
     */
    private String msg;

    /**
     * 业务数据
     */
    private T data;

    // ====== 静态构造方法 ======

    public static <T> ApiResponse<T> success(T data) {
        ApiResponse<T> resp = new ApiResponse<>();
        resp.setCode(0);
        resp.setMsg("success");
        resp.setData(data);
        return resp;
    }

    public static <T> ApiResponse<T> success() {
        return success(null);
    }

    public static <T> ApiResponse<T> error(Integer code, String msg) {
        ApiResponse<T> resp = new ApiResponse<>();
        resp.setCode(code);
        resp.setMsg(msg);
        resp.setData(null);
        return resp;
    }

    public static <T> ApiResponse<T> error(String msg) {
        return error(500, msg);
    }
}
