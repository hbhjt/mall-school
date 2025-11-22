package com.mall.mall_demo.controller;

import com.mall.mall_demo.common.ApiResponse;
import com.mall.mall_demo.dto.OrderCreateRequest;
import com.mall.mall_demo.dto.OrderDetailVO;
import com.mall.mall_demo.entity.Order;
import com.mall.mall_demo.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    /**
     * 创建订单（模拟支付）
     */
    @PostMapping
    public ApiResponse<OrderDetailVO> createOrder(@Valid @RequestBody OrderCreateRequest request) {
        OrderDetailVO detail = orderService.createOrder(request);
        return ApiResponse.success(detail);
    }

    /**
     * 当前用户订单列表
     */
    @GetMapping
    public ApiResponse<List<Order>> listUserOrders(@RequestParam Long userId) {
        List<Order> orders = orderService.listUserOrders(userId);
        return ApiResponse.success(orders);
    }

    /**
     * 订单详情
     */
    @GetMapping("/{orderNo}")
    public ApiResponse<OrderDetailVO> getOrderDetail(@PathVariable String orderNo,
                                                     @RequestParam Long userId) {
        OrderDetailVO detail = orderService.getOrderDetail(orderNo, userId);
        return ApiResponse.success(detail);
    }

    /**
     * 删除订单记录（逻辑删除）
     */
    @DeleteMapping("/{orderNo}")
    public ApiResponse<Void> deleteOrder(@PathVariable String orderNo,
                                         @RequestParam Long userId) {
        orderService.deleteOrder(orderNo, userId);
        return ApiResponse.success();
    }
}
