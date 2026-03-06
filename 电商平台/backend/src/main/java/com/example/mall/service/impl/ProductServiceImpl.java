package com.example.mall.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.mall.dto.ProductDTO;
import com.example.mall.entity.Category;
import com.example.mall.entity.Product;
import com.example.mall.repository.CategoryRepository;
import com.example.mall.repository.ProductRepository;
import com.example.mall.service.ProductService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 商品服务实现类
 */
@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public Product getProductById(Long id) {
        return productRepository.selectById(id);
    }

    @Override
    public List<ProductDTO> getAllProducts() {
        List<Product> products = productRepository.selectList(null);
        return convertToProductDTOList(products);
    }

    @Override
    public List<ProductDTO> getProductsByCategoryId(Long categoryId) {
        QueryWrapper<Product> wrapper = new QueryWrapper<>();
        wrapper.eq("category_id", categoryId);
        List<Product> products = productRepository.selectList(wrapper);
        return convertToProductDTOList(products);
    }

    @Override
    public Product saveProduct(Product product) {
        productRepository.insert(product);
        return product;
    }

    @Override
    public Product updateProduct(Product product) {
        productRepository.updateById(product);
        return product;
    }

    @Override
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

    /**
     * 将Product列表转换为ProductDTO列表
     */
    private List<ProductDTO> convertToProductDTOList(List<Product> products) {
        return products.stream()
                .map(product -> {
                    ProductDTO productDTO = new ProductDTO();
                    BeanUtils.copyProperties(product, productDTO);
                    // 获取分类名称
                    Category category = categoryRepository.selectById(product.getCategoryId());
                    if (category != null) {
                        productDTO.setCategoryName(category.getName());
                    }
                    return productDTO;
                })
                .collect(Collectors.toList());
    }
}
