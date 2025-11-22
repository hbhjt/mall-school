package com.mall.mall_demo.mapper;

import com.mall.mall_demo.entity.CartItem;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface CartItemMapper {

    int insert(CartItem cartItem);

    int update(CartItem cartItem);

    int deleteById(@Param("id") Long id);

    CartItem selectById(@Param("id") Long id);

    CartItem selectByUserAndProduct(@Param("userId") Long userId,
                                    @Param("productId") Long productId);

    List<CartItem> selectByUserId(@Param("userId") Long userId);
}
