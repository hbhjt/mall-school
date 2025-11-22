package com.mall.mall_demo.service;

import com.mall.mall_demo.dto.OrderCreateRequest;
import com.mall.mall_demo.dto.OrderDetailVO;
import com.mall.mall_demo.entity.Order;

import java.util.List;

public interface OrderService {

    /**
     * 创建订单（模拟支付）
     */
    OrderDetailVO createOrder(OrderCreateRequest request);

    /**
     * 当前用户订单列表
     */
    List<Order> listUserOrders(Long userId);

    /**
     * 查看订单详情
     */
    OrderDetailVO getOrderDetail(String orderNo, Long userId);

    /**
     * 删除订单记录（逻辑删除）
     */
    void deleteOrder(String orderNo, Long userId);
}
