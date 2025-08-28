package com.merry_mart.accounting_system.service;

import com.merry_mart.accounting_system.model.Category;
import com.merry_mart.accounting_system.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    // ------------------ CREATE ------------------
    public void createCategory(Category category) {
        categoryRepository.createCategory(category);
    }

    // ------------------ READ ------------------
    public List<Category> getAllCategories() {
        return categoryRepository.selectAllCategories();
    }

    public Category getCategoryById(int id) {
        return categoryRepository.selectCategoryById(id);
    }

    // ------------------ UPDATE ------------------
    public void updateCategory(Category category) {
        categoryRepository.updateCategory(category);
    }

    // ------------------ DELETE ------------------
    public void deleteCategory(int id) {
        categoryRepository.deleteCategory(id);
    }
}
