package com.mall.mall_demo.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
public class OrderCreateRequest {

    @NotNull(message = "用户ID不能为空")
    private Long userId;

    @NotEmpty(message = "购物车项不能为空")
    private List<Long> cartItemIds;

    @NotNull(message = "收货人姓名不能为空")
    private String receiverName;

    @NotNull(message = "收货人电话不能为空")
    private String receiverPhone;

    @NotNull(message = "收货地址不能为空")
    private String receiverAddress;

    private String remark;
}
