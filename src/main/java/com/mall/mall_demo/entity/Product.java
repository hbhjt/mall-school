package com.mall.mall_demo.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class Product {

    private Long id;
    private String name;
    private String subTitle;
    private String description;
    private String mainImage;
    private BigDecimal price;
    private Integer stock;
    private Integer status;        // 0-下架 1-上架
    private Long categoryId;
    private Long merchantId;
    private Integer isNew;         // 0-否 1-是
    private BigDecimal discountPrice;
    private LocalDateTime discountStart;
    private LocalDateTime discountEnd;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
