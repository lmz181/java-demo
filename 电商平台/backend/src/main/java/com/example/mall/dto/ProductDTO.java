package com.example.mall.dto;

import lombok.Data;

import java.math.BigDecimal;

/**
 * 商品数据传输对象
 */
@Data
public class ProductDTO {
    private Long id;
    private String name;
    private String description;
    private BigDecimal price;
    private Integer stock;
    private Long categoryId;
    private String categoryName;
    private String image;
}
