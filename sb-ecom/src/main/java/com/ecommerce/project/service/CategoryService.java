package com.ecommerce.project.service;

import com.ecommerce.project.model.Category;

import java.util.List;

public interface CategoryService {
    List<Category> getAllCategories();
    void CreateCategory(Category category);


    String DeleteCategory(Long categoryId);

    Category UpdateCategory(Category category,Long categoryId);
}
