package com.mall.mall_demo.mapper;

import com.mall.mall_demo.entity.Order;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface OrderMapper {

    int insert(Order order);

    Order selectByOrderNoAndUser(@Param("orderNo") String orderNo,
                                 @Param("userId") Long userId);

    List<Order> selectByUser(@Param("userId") Long userId);

    int logicDelete(@Param("orderNo") String orderNo,
                    @Param("userId") Long userId);
}
