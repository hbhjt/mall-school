package com.mall.mall_demo.service.impl;

import com.mall.mall_demo.common.BusinessException;
import com.mall.mall_demo.common.ErrorCode;
import com.mall.mall_demo.dto.OrderCreateRequest;
import com.mall.mall_demo.dto.OrderDetailVO;
import com.mall.mall_demo.dto.OrderItemVO;
import com.mall.mall_demo.entity.CartItem;
import com.mall.mall_demo.entity.Order;
import com.mall.mall_demo.entity.OrderItem;
import com.mall.mall_demo.entity.Product;
import com.mall.mall_demo.mapper.CartItemMapper;
import com.mall.mall_demo.mapper.OrderItemMapper;
import com.mall.mall_demo.mapper.OrderMapper;
import com.mall.mall_demo.mapper.ProductMapper;
import com.mall.mall_demo.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderMapper orderMapper;
    private final OrderItemMapper orderItemMapper;
    private final CartItemMapper cartItemMapper;
    private final ProductMapper productMapper;

    @Override
    @Transactional
    public OrderDetailVO createOrder(OrderCreateRequest request) {
        Long userId = request.getUserId();

        // 1. 查询购物车项
        List<CartItem> cartItems = new ArrayList<>();
        for (Long cartItemId : request.getCartItemIds()) {
            CartItem item = cartItemMapper.selectById(cartItemId);
            if (item == null || !Objects.equals(item.getUserId(), userId)) {
                throw new BusinessException(ErrorCode.BUSINESS_ERROR, "购物车项不存在或不属于当前用户");
            }
            cartItems.add(item);
        }
        if (cartItems.isEmpty()) {
            throw new BusinessException(ErrorCode.BUSINESS_ERROR, "购物车为空");
        }

        // 2. 查询商品 & 校验库存
        Map<Long, Product> productMap = new HashMap<>();
        BigDecimal totalAmount = BigDecimal.ZERO;

        for (CartItem cartItem : cartItems) {
            Product product = productMapper.selectById(cartItem.getProductId());
            if (product == null) {
                throw new BusinessException(ErrorCode.NOT_FOUND, "商品不存在或已下架");
            }
            if (product.getStock() < cartItem.getQuantity()) {
                throw new BusinessException(ErrorCode.BUSINESS_ERROR,
                        "商品库存不足：" + product.getName());
            }
            productMap.put(product.getId(), product);

            BigDecimal itemTotal = product.getPrice()
                    .multiply(BigDecimal.valueOf(cartItem.getQuantity()));
            totalAmount = totalAmount.add(itemTotal);
        }

        // 暂时不考虑优惠，payAmount = totalAmount
        BigDecimal payAmount = totalAmount;

        // 3. 构造 Order
        Order order = new Order();
        order.setOrderNo(generateOrderNo());
        order.setUserId(userId);
        order.setTotalAmount(totalAmount);
        order.setPayAmount(payAmount);
        order.setStatus(1); // 1-已支付（模拟）
        order.setPayTime(LocalDateTime.now());
        order.setReceiverName(request.getReceiverName());
        order.setReceiverPhone(request.getReceiverPhone());
        order.setReceiverAddress(request.getReceiverAddress());
        order.setRemark(request.getRemark());
        order.setIsDeleted(0);

        int rows = orderMapper.insert(order);
        if (rows != 1) {
            throw new BusinessException(ErrorCode.BUSINESS_ERROR, "创建订单失败");
        }

        // 4. 构造 OrderItem 列表
        List<OrderItem> orderItems = new ArrayList<>();
        List<OrderItemVO> itemVOList = new ArrayList<>();

        for (CartItem cartItem : cartItems) {
            Product product = productMap.get(cartItem.getProductId());
            BigDecimal itemTotal = product.getPrice()
                    .multiply(BigDecimal.valueOf(cartItem.getQuantity()));

            OrderItem orderItem = new OrderItem();
            orderItem.setOrderId(order.getId());
            orderItem.setProductId(product.getId());
            orderItem.setProductName(product.getName());
            orderItem.setProductPrice(product.getPrice());
            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setTotalPrice(itemTotal);
            orderItems.add(orderItem);

            OrderItemVO vo = new OrderItemVO();
            vo.setProductId(product.getId());
            vo.setProductName(product.getName());
            vo.setProductPrice(product.getPrice());
            vo.setQuantity(cartItem.getQuantity());
            vo.setTotalPrice(itemTotal);
            itemVOList.add(vo);
        }

        // 批量插入订单明细
        if (!orderItems.isEmpty()) {
            orderItemMapper.insertBatch(orderItems);
        }

        // 5. 扣减库存
        for (CartItem cartItem : cartItems) {
            int affect = productMapper.decreaseStock(cartItem.getProductId(), cartItem.getQuantity());
            if (affect != 1) {
                throw new BusinessException(ErrorCode.BUSINESS_ERROR, "扣减库存失败");
            }
        }

        // 6. 删除购物车项
        for (CartItem cartItem : cartItems) {
            cartItemMapper.deleteById(cartItem.getId());
        }

        // 7. 组装返回结果
        OrderDetailVO detail = new OrderDetailVO();
        detail.setOrderNo(order.getOrderNo());
        detail.setUserId(order.getUserId());
        detail.setTotalAmount(order.getTotalAmount());
        detail.setPayAmount(order.getPayAmount());
        detail.setStatus(order.getStatus());
        detail.setPayTime(order.getPayTime());
        detail.setReceiverName(order.getReceiverName());
        detail.setReceiverPhone(order.getReceiverPhone());
        detail.setReceiverAddress(order.getReceiverAddress());
        detail.setRemark(order.getRemark());
        detail.setCreateTime(order.getCreateTime());
        detail.setItems(itemVOList);

        return detail;
    }

    @Override
    public List<Order> listUserOrders(Long userId) {
        return orderMapper.selectByUser(userId);
    }

    @Override
    public OrderDetailVO getOrderDetail(String orderNo, Long userId) {
        Order order = orderMapper.selectByOrderNoAndUser(orderNo, userId);
        if (order == null) {
            throw new BusinessException(ErrorCode.NOT_FOUND, "订单不存在");
        }

        List<OrderItem> orderItems = orderItemMapper.selectByOrderId(order.getId());
        List<OrderItemVO> itemVOList = new ArrayList<>();
        for (OrderItem item : orderItems) {
            OrderItemVO vo = new OrderItemVO();
            vo.setProductId(item.getProductId());
            vo.setProductName(item.getProductName());
            vo.setProductPrice(item.getProductPrice());
            vo.setQuantity(item.getQuantity());
            vo.setTotalPrice(item.getTotalPrice());
            itemVOList.add(vo);
        }

        OrderDetailVO detail = new OrderDetailVO();
        detail.setOrderNo(order.getOrderNo());
        detail.setUserId(order.getUserId());
        detail.setTotalAmount(order.getTotalAmount());
        detail.setPayAmount(order.getPayAmount());
        detail.setStatus(order.getStatus());
        detail.setPayTime(order.getPayTime());
        detail.setReceiverName(order.getReceiverName());
        detail.setReceiverPhone(order.getReceiverPhone());
        detail.setReceiverAddress(order.getReceiverAddress());
        detail.setRemark(order.getRemark());
        detail.setCreateTime(order.getCreateTime());
        detail.setItems(itemVOList);

        return detail;
    }

    @Override
    public void deleteOrder(String orderNo, Long userId) {
        Order order = orderMapper.selectByOrderNoAndUser(orderNo, userId);
        if (order == null) {
            throw new BusinessException(ErrorCode.NOT_FOUND, "订单不存在");
        }
        int rows = orderMapper.logicDelete(orderNo, userId);
        if (rows != 1) {
            throw new BusinessException(ErrorCode.BUSINESS_ERROR, "删除订单失败");
        }
    }

    private String generateOrderNo() {
        // 简单版：时间戳 + 4位随机数
        return System.currentTimeMillis() + String.valueOf((int) ((Math.random() * 9 + 1) * 1000));
    }
}
