package com.mall.mall_demo.service;

import com.mall.mall_demo.dto.CartAddRequest;
import com.mall.mall_demo.dto.CartItemVO;
import com.mall.mall_demo.dto.CartUpdateRequest;

import java.math.BigDecimal;
import java.util.List;

public interface CartService {

    void addToCart(CartAddRequest request);

    void updateCartItem(CartUpdateRequest request);

    void removeCartItem(Long id);

    /**
     * 返回某个用户的购物车列表
     */
    List<CartItemVO> listCartItems(Long userId);

    /**
     * 返回购物车总价（只统计 selected = 1 的）
     */
    BigDecimal getCartTotal(Long userId);
}
