package com.grocerystore.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import com.grocerystore.model.Category;
import com.grocerystore.model.Product;
import com.grocerystore.service.CategoryService;
import com.grocerystore.service.ProductService;

@Controller
public class ProductController {

	private final ProductService productService;
	private final CategoryService categoryService;

	public ProductController(ProductService productService, CategoryService categoryService) {
		this.productService = productService;
		this.categoryService = categoryService;
	}

	@GetMapping("/products")
	public String listProducts(@RequestParam(value = "q", required = false) String q,
							  @RequestParam(value = "categoryId", required = false) Long categoryId,
							  Model model) {
		List<Product> products;
		Category selectedCategory = null;

		if (categoryId != null) {
			selectedCategory = categoryService.findById(categoryId).orElse(null);
			if (selectedCategory != null) {
				products = productService.findByCategory(selectedCategory);
			} else {
				products = productService.findAll();
			}
		} else if (q != null && !q.isBlank()) {
			products = productService.searchByName(q);
		} else {
			products = productService.findAll();
		}

		List<Category> categories = categoryService.findAll();

		model.addAttribute("products", products);
		model.addAttribute("categories", categories);
		model.addAttribute("selectedCategory", selectedCategory);
		model.addAttribute("searchQuery", q);
		return "product-list";
	}

	@GetMapping("/products/{id}")
	public String productDetail(@PathVariable Long id, Model model) {
		Product product = productService.findById(id).orElse(null);
		if (product == null) {
			return "redirect:/products";
		}
		model.addAttribute("product", product);
		return "product-detail";
	}
}
