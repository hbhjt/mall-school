package com.mall.mall_demo.controller;

import com.mall.mall_demo.common.ApiResponse;
import com.mall.mall_demo.dto.CartAddRequest;
import com.mall.mall_demo.dto.CartItemVO;
import com.mall.mall_demo.dto.CartUpdateRequest;
import com.mall.mall_demo.service.CartService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    /**
     * 加入购物车
     */
    @PostMapping
    public ApiResponse<Void> addToCart(@Valid @RequestBody CartAddRequest request) {
        cartService.addToCart(request);
        return ApiResponse.success();
    }

    /**
     * 更新购物车项（数量 / 选中状态）
     */
    @PutMapping("/{id}")
    public ApiResponse<Void> updateCartItem(@PathVariable Long id,
                                            @Valid @RequestBody CartUpdateRequest request) {
        request.setId(id);
        cartService.updateCartItem(request);
        return ApiResponse.success();
    }

    /**
     * 删除购物车项
     */
    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteCartItem(@PathVariable Long id) {
        cartService.removeCartItem(id);
        return ApiResponse.success();
    }

    /**
     * 查看购物车列表 + 总价
     */
    @GetMapping
    public ApiResponse<CartPageResponse> listCart(@RequestParam Long userId) {
        List<CartItemVO> items = cartService.listCartItems(userId);
        BigDecimal total = cartService.getCartTotal(userId);

        CartPageResponse resp = new CartPageResponse();
        resp.setItems(items);
        resp.setTotalAmount(total);

        return ApiResponse.success(resp);
    }

    /**
     * 内部使用的简单响应类
     */
    @lombok.Data
    private static class CartPageResponse {
        private List<CartItemVO> items;
        private BigDecimal totalAmount;
    }
}
