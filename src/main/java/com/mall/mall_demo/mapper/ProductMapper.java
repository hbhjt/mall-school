package com.mall.mall_demo.mapper;

import com.mall.mall_demo.entity.Product;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface ProductMapper {

    int decreaseStock(@Param("productId") Long productId,
                      @Param("num") Integer num);


    int insert(Product product);

    int update(Product product);

    Product selectById(@Param("id") Long id);

    /**
     * 逻辑下架（可以直接删，看你喜好）
     */
    int logicDelete(@Param("id") Long id);

    /**
     * 条件查询列表（用户端）
     */
    List<Product> selectList(
            @Param("keyword") String keyword,
            @Param("categoryId") Long categoryId,
            @Param("isNew") Integer isNew,
            @Param("offset") Integer offset,
            @Param("pageSize") Integer pageSize
    );

    /**
     * 查询新品
     */
    List<Product> selectNewList(@Param("limit") Integer limit);

    /**
     * 商家自己的商品列表（简单版）
     */
    List<Product> selectByMerchant(
            @Param("merchantId") Long merchantId,
            @Param("offset") Integer offset,
            @Param("pageSize") Integer pageSize
    );
}
