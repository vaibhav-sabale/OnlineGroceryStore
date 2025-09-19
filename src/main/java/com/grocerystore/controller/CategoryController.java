package com.grocerystore.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import com.grocerystore.model.Category;
import com.grocerystore.model.Product;
import com.grocerystore.service.CategoryService;
import com.grocerystore.service.ProductService;

@Controller
@RequestMapping("/categories")
public class CategoryController {

    private final CategoryService categoryService;
    private final ProductService productService;

    public CategoryController(CategoryService categoryService, ProductService productService) {
        this.categoryService = categoryService;
        this.productService = productService;
    }

    @GetMapping
    public String listCategories(Model model) {
        List<Category> categories = categoryService.findAll();
        model.addAttribute("categories", categories);
        return "category-list";
    }

    @GetMapping("/{id}/products")
    public String productsByCategory(@PathVariable Long id, Model model) {
        Category category = categoryService.findById(id).orElse(null);
        if (category == null) {
            return "redirect:/categories";
        }

        List<Product> products = productService.findByCategory(category);
        List<Category> allCategories = categoryService.findAll();

        model.addAttribute("category", category);
        model.addAttribute("products", products);
        model.addAttribute("categories", allCategories);
        return "product-list";
    }
}