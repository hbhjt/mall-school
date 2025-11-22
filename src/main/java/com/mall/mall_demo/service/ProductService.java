package com.mall.mall_demo.service;

import com.mall.mall_demo.dto.ProductCreateRequest;
import com.mall.mall_demo.dto.ProductQueryRequest;
import com.mall.mall_demo.dto.ProductUpdateRequest;
import com.mall.mall_demo.entity.Product;

import java.util.List;

public interface ProductService {

    void createProduct(ProductCreateRequest request);

    void updateProduct(ProductUpdateRequest request);

    void deleteProduct(Long id);

    Product getProductById(Long id);

    List<Product> listProducts(ProductQueryRequest request);

    List<Product> listNewProducts(Integer limit);
}
