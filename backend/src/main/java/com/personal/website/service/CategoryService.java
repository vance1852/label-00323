package com.personal.website.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.personal.website.entity.Category;
import com.personal.website.mapper.CategoryMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class CategoryService {
    
    private final CategoryMapper categoryMapper;
    
    public List<Category> getAllCategories() {
        return categoryMapper.selectCategoriesWithCount();
    }
    
    public List<Category> getCategoriesSimple() {
        return categoryMapper.selectList(
            new LambdaQueryWrapper<Category>().orderByAsc(Category::getSortOrder)
        );
    }
    
    @Transactional
    public Category createCategory(Category category) {
        category.setCreatedAt(LocalDateTime.now());
        categoryMapper.insert(category);
        log.info("Created category: id={}, name={}", category.getId(), category.getName());
        return category;
    }
    
    @Transactional
    public Category updateCategory(Long id, Category category) {
        Category existing = categoryMapper.selectById(id);
        if (existing == null) {
            throw new RuntimeException("分类不存在");
        }
        existing.setName(category.getName());
        existing.setDescription(category.getDescription());
        existing.setSortOrder(category.getSortOrder());
        categoryMapper.updateById(existing);
        log.info("Updated category: id={}", id);
        return existing;
    }
    
    @Transactional
    public void deleteCategory(Long id) {
        categoryMapper.deleteById(id);
        log.info("Deleted category: id={}", id);
    }
}
