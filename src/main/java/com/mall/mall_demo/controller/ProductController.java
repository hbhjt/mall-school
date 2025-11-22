package com.mall.mall_demo.controller;

import com.mall.mall_demo.common.ApiResponse;
import com.mall.mall_demo.dto.ProductCreateRequest;
import com.mall.mall_demo.dto.ProductQueryRequest;
import com.mall.mall_demo.dto.ProductUpdateRequest;
import com.mall.mall_demo.entity.Product;
import com.mall.mall_demo.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    // ===========================
    // 用户端接口
    // ===========================

    /**
     * 商品列表查询
     */
    @GetMapping("/api/products")
    public ApiResponse<List<Product>> listProducts(ProductQueryRequest request) {
        List<Product> list = productService.listProducts(request);
        return ApiResponse.success(list);
    }

    /**
     * 商品详情
     */
    @GetMapping("/api/products/{id}")
    public ApiResponse<Product> getProduct(@PathVariable Long id) {
        Product product = productService.getProductById(id);
        return ApiResponse.success(product);
    }

    /**
     * 新品推荐
     */
    @GetMapping("/api/products/new")
    public ApiResponse<List<Product>> listNewProducts(
            @RequestParam(value = "limit", required = false) Integer limit) {
        List<Product> list = productService.listNewProducts(limit);
        return ApiResponse.success(list);
    }

    // ===========================
    // 商家端接口（暂时用 merchantId 参数）
    // ===========================

    /**
     * 商家上架商品
     */
    @PostMapping("/api/merchant/products")
    public ApiResponse<Void> createProduct(@Valid @RequestBody ProductCreateRequest request) {
        productService.createProduct(request);
        return ApiResponse.success();
    }

    /**
     * 商家更新商品信息
     */
    @PutMapping("/api/merchant/products")
    public ApiResponse<Void> updateProduct(@Valid @RequestBody ProductUpdateRequest request) {
        productService.updateProduct(request);
        return ApiResponse.success();
    }

    /**
     * 商家删除商品（逻辑下架）
     */
    @DeleteMapping("/api/merchant/products/{id}")
    public ApiResponse<Void> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return ApiResponse.success();
    }
}
