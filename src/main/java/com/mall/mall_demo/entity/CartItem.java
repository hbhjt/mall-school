package com.mall.mall_demo.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CartItem {

    private Long id;
    private Long userId;
    private Long productId;
    private Integer quantity;
    private Integer selected;       // 1-选中 0-未选中
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
