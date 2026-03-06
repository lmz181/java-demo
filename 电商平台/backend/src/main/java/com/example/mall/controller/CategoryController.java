package com.example.mall.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.mall.entity.Category;
import com.example.mall.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 商品分类控制器
 */
@RestController
@RequestMapping("/categories")
public class CategoryController {

    @Autowired
    private CategoryRepository categoryRepository;

    /**
     * 获取所有分类
     */
    @GetMapping
    public List<Category> getAllCategories() {
        return categoryRepository.selectList(null);
    }

    /**
     * 根据ID获取分类
     */
    @GetMapping("/{id}")
    public Category getCategoryById(@PathVariable Long id) {
        return categoryRepository.selectById(id);
    }

    /**
     * 创建分类
     */
    @PostMapping
    public Category createCategory(@RequestBody Category category) {
        categoryRepository.insert(category);
        return category;
    }

    /**
     * 更新分类
     */
    @PutMapping("/{id}")
    public Category updateCategory(@PathVariable Long id, @RequestBody Category category) {
        category.setId(id);
        categoryRepository.updateById(category);
        return category;
    }

    /**
     * 删除分类
     */
    @DeleteMapping("/{id}")
    public void deleteCategory(@PathVariable Long id) {
        categoryRepository.deleteById(id);
    }
}
