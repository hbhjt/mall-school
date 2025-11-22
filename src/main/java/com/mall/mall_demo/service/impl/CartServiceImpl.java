package com.mall.mall_demo.service.impl;

import com.mall.mall_demo.common.BusinessException;
import com.mall.mall_demo.common.ErrorCode;
import com.mall.mall_demo.dto.CartAddRequest;
import com.mall.mall_demo.dto.CartItemVO;
import com.mall.mall_demo.dto.CartUpdateRequest;
import com.mall.mall_demo.entity.CartItem;
import com.mall.mall_demo.entity.Product;
import com.mall.mall_demo.mapper.CartItemMapper;
import com.mall.mall_demo.mapper.ProductMapper;
import com.mall.mall_demo.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CartServiceImpl implements CartService {

    private final CartItemMapper cartItemMapper;
    private final ProductMapper productMapper;

    @Override
    public void addToCart(CartAddRequest request) {
        // 1. 校验商品是否存在 & 上架
        Product product = productMapper.selectById(request.getProductId());
        if (product == null) {
            throw new BusinessException(ErrorCode.NOT_FOUND, "商品不存在或已下架");
        }

        // 2. 查一下购物车里有没有同一个商品
        CartItem exist = cartItemMapper.selectByUserAndProduct(request.getUserId(), request.getProductId());
        if (exist != null) {
            // 已存在则数量累加
            CartItem update = new CartItem();
            update.setId(exist.getId());
            update.setQuantity(exist.getQuantity() + request.getQuantity());
            int rows = cartItemMapper.update(update);
            if (rows != 1) {
                throw new BusinessException(ErrorCode.BUSINESS_ERROR, "更新购物车失败");
            }
        } else {
            // 不存在则新增一条
            CartItem item = new CartItem();
            item.setUserId(request.getUserId());
            item.setProductId(request.getProductId());
            item.setQuantity(request.getQuantity());
            item.setSelected(1);

            int rows = cartItemMapper.insert(item);
            if (rows != 1) {
                throw new BusinessException(ErrorCode.BUSINESS_ERROR, "加入购物车失败");
            }
        }
    }

    @Override
    public void updateCartItem(CartUpdateRequest request) {
        CartItem db = cartItemMapper.selectById(request.getId());
        if (db == null) {
            throw new BusinessException(ErrorCode.NOT_FOUND, "购物车项不存在");
        }

        CartItem item = new CartItem();
        item.setId(request.getId());
        item.setQuantity(request.getQuantity());
        item.setSelected(request.getSelected());

        int rows = cartItemMapper.update(item);
        if (rows != 1) {
            throw new BusinessException(ErrorCode.BUSINESS_ERROR, "更新购物车失败");
        }
    }

    @Override
    public void removeCartItem(Long id) {
        CartItem db = cartItemMapper.selectById(id);
        if (db == null) {
            throw new BusinessException(ErrorCode.NOT_FOUND, "购物车项不存在");
        }
        int rows = cartItemMapper.deleteById(id);
        if (rows != 1) {
            throw new BusinessException(ErrorCode.BUSINESS_ERROR, "删除购物车项失败");
        }
    }

    @Override
    public List<CartItemVO> listCartItems(Long userId) {
        List<CartItem> cartItems = cartItemMapper.selectByUserId(userId);
        List<CartItemVO> result = new ArrayList<>();
        for (CartItem cartItem : cartItems) {
            Product product = productMapper.selectById(cartItem.getProductId());
            if (product == null) {
                // 商品已经下架/删除，可选择跳过
                continue;
            }
            CartItemVO vo = new CartItemVO();
            vo.setId(cartItem.getId());
            vo.setProductId(cartItem.getProductId());
            vo.setProductName(product.getName());
            vo.setProductImage(product.getMainImage());
            vo.setProductPrice(product.getPrice());
            vo.setQuantity(cartItem.getQuantity());
            vo.setSelected(cartItem.getSelected());

            BigDecimal itemTotal = product.getPrice()
                    .multiply(BigDecimal.valueOf(cartItem.getQuantity()));
            vo.setItemTotal(itemTotal);

            result.add(vo);
        }
        return result;
    }

    @Override
    public BigDecimal getCartTotal(Long userId) {
        List<CartItemVO> list = listCartItems(userId);
        BigDecimal total = BigDecimal.ZERO;
        for (CartItemVO vo : list) {
            if (vo.getSelected() != null && vo.getSelected() == 1) {
                total = total.add(vo.getItemTotal());
            }
        }
        return total;
    }
}
