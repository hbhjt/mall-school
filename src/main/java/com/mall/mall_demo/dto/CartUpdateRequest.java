package com.mall.mall_demo.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CartUpdateRequest {

    @NotNull(message = "购物车ID不能为空")
    private Long id;

    @Min(value = 1, message = "数量至少为1")
    private Integer quantity;

    // 选中状态可选：1-选中 0-未选中
    private Integer selected;
}
