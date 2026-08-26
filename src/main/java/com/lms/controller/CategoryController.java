package com.lms.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.lms.entity.Category;
import com.lms.service.CategoryService;

@Controller
@RequestMapping("/category")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;


    // 1. Open Category Form
    @GetMapping("/form")
    public String openCategoryForm(Model model) {

        model.addAttribute("category", new Category());

        return "category-form";
    }


    // 2. Save Category
    @PostMapping("/save")
    public String saveCategory(@ModelAttribute Category category) {

        categoryService.saveCategory(category);

        return "redirect:/category/list";
    }


    // 3. Get All Categories
    @GetMapping("/list")
    public String getAllCategories(Model model) {

        model.addAttribute(
                "categories",
                categoryService.getAllCategories()
        );

        return "category-list";
    }


    // 4. Open Update Form
    @GetMapping("/edit")
    public String editCategory(
            @RequestParam("id") int id,
            Model model) {

        Category category = categoryService.getCategoryById(id);

        model.addAttribute("category", category);

        return "category-form";
    }


    // 5. Update Category
    @PostMapping("/update")
    public String updateCategory(
            @ModelAttribute Category category) {

        categoryService.updateCategory(category);

        return "redirect:/category/list";
    }


    // 6. View Category
    @GetMapping("/view")
    public String viewCategory(
            @RequestParam("id") int id,
            Model model) {

        Category category = categoryService.getCategoryById(id);

        model.addAttribute("category", category);

        return "category-details";
    }


    // 7. Delete Category
    @GetMapping("/delete")
    public String deleteCategory(
            @RequestParam("id") int id) {

        categoryService.deleteCategory(id);

        return "redirect:/category/list";
    }
}