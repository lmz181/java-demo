package com.example.mall.service;

import com.example.mall.dto.ProductDTO;
import com.example.mall.entity.Product;

import java.util.List;

/**
 * 商品服务接口
 */
public interface ProductService {
    /**
     * 根据ID获取商品
     */
    Product getProductById(Long id);

    /**
     * 获取所有商品
     */
    List<ProductDTO> getAllProducts();

    /**
     * 根据分类ID获取商品
     */
    List<ProductDTO> getProductsByCategoryId(Long categoryId);

    /**
     * 保存商品
     */
    Product saveProduct(Product product);

    /**
     * 更新商品
     */
    Product updateProduct(Product product);

    /**
     * 删除商品
     */
    void deleteProduct(Long id);
}
