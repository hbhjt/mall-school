package com.mall.mall_demo.service.impl;

import com.mall.mall_demo.common.BusinessException;
import com.mall.mall_demo.common.ErrorCode;
import com.mall.mall_demo.dto.ProductCreateRequest;
import com.mall.mall_demo.dto.ProductQueryRequest;
import com.mall.mall_demo.dto.ProductUpdateRequest;
import com.mall.mall_demo.entity.Product;
import com.mall.mall_demo.mapper.ProductMapper;
import com.mall.mall_demo.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductMapper productMapper;

    @Override
    public void createProduct(ProductCreateRequest request) {
        Product product = new Product();
        product.setName(request.getName());
        product.setSubTitle(request.getSubTitle());
        product.setDescription(request.getDescription());
        product.setMainImage(request.getMainImage());
        product.setPrice(request.getPrice());
        product.setStock(request.getStock());
        product.setCategoryId(request.getCategoryId());
        product.setMerchantId(request.getMerchantId());
        product.setIsNew(request.getIsNew() == null ? 0 : request.getIsNew());
        product.setDiscountPrice(request.getDiscountPrice());
        product.setDiscountStart(request.getDiscountStart());
        product.setDiscountEnd(request.getDiscountEnd());

        int rows = productMapper.insert(product);
        if (rows != 1) {
            throw new BusinessException(ErrorCode.BUSINESS_ERROR, "新增商品失败");
        }
    }

    @Override
    public void updateProduct(ProductUpdateRequest request) {
        Product db = productMapper.selectById(request.getId());
        if (db == null) {
            throw new BusinessException(ErrorCode.NOT_FOUND, "商品不存在");
        }

        Product product = new Product();
        product.setId(request.getId());
        product.setName(request.getName());
        product.setSubTitle(request.getSubTitle());
        product.setDescription(request.getDescription());
        product.setMainImage(request.getMainImage());
        product.setPrice(request.getPrice());
        product.setStock(request.getStock());
        product.setCategoryId(request.getCategoryId());
        product.setStatus(request.getStatus());
        product.setIsNew(request.getIsNew());
        product.setDiscountPrice(request.getDiscountPrice());
        product.setDiscountStart(request.getDiscountStart());
        product.setDiscountEnd(request.getDiscountEnd());

        int rows = productMapper.update(product);
        if (rows != 1) {
            throw new BusinessException(ErrorCode.BUSINESS_ERROR, "更新商品失败");
        }
    }

    @Override
    public void deleteProduct(Long id) {
        Product db = productMapper.selectById(id);
        if (db == null) {
            throw new BusinessException(ErrorCode.NOT_FOUND, "商品不存在");
        }
        int rows = productMapper.logicDelete(id);
        if (rows != 1) {
            throw new BusinessException(ErrorCode.BUSINESS_ERROR, "删除商品失败");
        }
    }

    @Override
    public Product getProductById(Long id) {
        Product product = productMapper.selectById(id);
        if (product == null) {
            throw new BusinessException(ErrorCode.NOT_FOUND, "商品不存在或已下架");
        }
        return product;
    }

    @Override
    public List<Product> listProducts(ProductQueryRequest request) {
        int pageNum = request.getPageNum() == null || request.getPageNum() < 1 ? 1 : request.getPageNum();
        int pageSize = request.getPageSize() == null || request.getPageSize() < 1 ? 10 : request.getPageSize();
        int offset = (pageNum - 1) * pageSize;

        return productMapper.selectList(
                request.getKeyword(),
                request.getCategoryId(),
                request.getIsNew(),
                offset,
                pageSize
        );
    }

    @Override
    public List<Product> listNewProducts(Integer limit) {
        if (limit == null || limit <= 0) {
            limit = 10;
        }
        return productMapper.selectNewList(limit);
    }
}
