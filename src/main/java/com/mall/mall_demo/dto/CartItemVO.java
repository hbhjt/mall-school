package com.mall.mall_demo.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class CartItemVO {

    private Long id;
    private Long productId;
    private String productName;
    private String productImage;
    private BigDecimal productPrice;
    private Integer quantity;
    private Integer selected;

    // 小计 = 单价 * 数量
    private BigDecimal itemTotal;
}
