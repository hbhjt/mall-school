package com.mall.mall_demo.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class ProductCreateRequest {

    @NotBlank(message = "商品名称不能为空")
    private String name;

    private String subTitle;

    private String description;

    private String mainImage;

    @NotNull(message = "价格不能为空")
    @Min(value = 0, message = "价格不能为负")
    private BigDecimal price;

    @NotNull(message = "库存不能为空")
    @Min(value = 0, message = "库存不能为负")
    private Integer stock;

    private Long categoryId;

    /**
     * 临时先从前端传，后续从登录用户中取
     */
    @NotNull(message = "商家ID不能为空")
    private Long merchantId;

    private Integer isNew; // 0/1

    private BigDecimal discountPrice;

    private LocalDateTime discountStart;

    private LocalDateTime discountEnd;
}
