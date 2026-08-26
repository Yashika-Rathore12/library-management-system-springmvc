package com.lms.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.lms.dao.CategoryDao;
import com.lms.entity.Category;

@Service
@Transactional
public class CategoryService {

    @Autowired
    private CategoryDao categoryDao;


    // 1. Save Category
    public void saveCategory(Category category) {

        categoryDao.saveCategory(category);
    }


    // 2. Get All Categories
    public List<Category> getAllCategories() {

        return categoryDao.getAllCategories();
    }


    // 3. Get Category By ID
    public Category getCategoryById(int id) {

        return categoryDao.getCategoryById(id);
    }


    // 4. Update Category
    public void updateCategory(Category category) {

        categoryDao.updateCategory(category);
    }


    // 5. Delete Category
    public void deleteCategory(int id) {

        categoryDao.deleteCategory(id);
    }
}