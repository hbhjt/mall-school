package com.mall.mall_demo.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class OrderDetailVO {

    private String orderNo;
    private Long userId;
    private BigDecimal totalAmount;
    private BigDecimal payAmount;
    private Integer status;
    private LocalDateTime payTime;

    private String receiverName;
    private String receiverPhone;
    private String receiverAddress;
    private String remark;

    private LocalDateTime createTime;

    private List<OrderItemVO> items;
}
