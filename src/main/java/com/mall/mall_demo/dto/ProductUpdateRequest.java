package com.mall.mall_demo.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class ProductUpdateRequest {

    @NotNull(message = "商品ID不能为空")
    private Long id;

    private String name;
    private String subTitle;
    private String description;
    private String mainImage;
    private BigDecimal price;
    private Integer stock;
    private Long categoryId;
    private Integer status;    // 0-下架 1-上架
    private Integer isNew;
    private BigDecimal discountPrice;
    private LocalDateTime discountStart;
    private LocalDateTime discountEnd;
}
