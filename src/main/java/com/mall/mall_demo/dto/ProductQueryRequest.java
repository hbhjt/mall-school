package com.mall.mall_demo.dto;

import lombok.Data;

@Data
public class ProductQueryRequest {

    private String keyword;

    private Long categoryId;

    private Integer isNew;   // 0/1，可选

    private Integer pageNum = 1;

    private Integer pageSize = 10;
}
