package com.grocerystore.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.grocerystore.model.Category;
import com.grocerystore.model.Product;
import com.grocerystore.model.User;
import com.grocerystore.service.CategoryService;
import com.grocerystore.service.OrderService;
import com.grocerystore.service.ProductService;
import com.grocerystore.service.UserService;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final ProductService productService;
    private final CategoryService categoryService;
    private final OrderService orderService;
    private final UserService userService;

    public AdminController(ProductService productService, CategoryService categoryService, OrderService orderService, UserService userService) {
        this.productService = productService;
        this.categoryService = categoryService;
        this.orderService = orderService;
        this.userService = userService;
    }

    // Check admin access
    private boolean isAdmin(HttpSession session) {
        User user = (User) session.getAttribute("user");
        return user != null && "ADMIN".equals(user.getRole());
    }

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        if (!isAdmin(session)) {
            return "redirect:/auth/login";
        }

        List<Product> products = productService.findAll();
        List<Category> categories = categoryService.findAll();

        model.addAttribute("totalProducts", products.size());
        model.addAttribute("totalCategories", categories.size());
        model.addAttribute("lowStockProducts", products.stream().filter(p -> p.getStock() < 10).count());

        return "admin/dashboard";
    }

    @GetMapping("/products")
    public String manageProducts(HttpSession session, Model model) {
        if (!isAdmin(session)) {
            return "redirect:/auth/login";
        }

        List<Product> products = productService.findAll();
        List<Category> categories = categoryService.findAll();

        model.addAttribute("products", products);
        model.addAttribute("categories", categories);
        return "admin/products";
    }

    @GetMapping("/products/new")
    public String newProductForm(HttpSession session, Model model) {
        if (!isAdmin(session)) {
            return "redirect:/auth/login";
        }

        List<Category> categories = categoryService.findAll();
        model.addAttribute("product", new Product());
        model.addAttribute("categories", categories);
        return "admin/product-form";
    }

    @PostMapping("/products/new")
    public String createProduct(@Valid @ModelAttribute Product product,
                               BindingResult result,
                               @RequestParam Long categoryId,
                               @RequestParam(required = false) String imageUrl,
                               HttpSession session,
                               Model model,
                               RedirectAttributes redirectAttributes) {

        if (!isAdmin(session)) {
            return "redirect:/auth/login";
        }

        if (result.hasErrors()) {
            List<Category> categories = categoryService.findAll();
            model.addAttribute("categories", categories);
            return "admin/product-form";
        }

        Optional<Category> categoryOpt = categoryService.findById(categoryId);
        if (categoryOpt.isEmpty()) {
            model.addAttribute("error", "Invalid category selected");
            List<Category> categories = categoryService.findAll();
            model.addAttribute("categories", categories);
            return "admin/product-form";
        }

        product.setCategory(categoryOpt.get());
        if (imageUrl != null && !imageUrl.trim().isEmpty()) {
            product.setImageUrl(imageUrl.trim());
        }
        productService.save(product);

        redirectAttributes.addFlashAttribute("success", "Product created successfully!");
        return "redirect:/admin/products";
    }

    @GetMapping("/products/edit/{id}")
    public String editProductForm(@PathVariable Long id, HttpSession session, Model model) {
        if (!isAdmin(session)) {
            return "redirect:/auth/login";
        }

        Optional<Product> productOpt = productService.findById(id);
        if (productOpt.isEmpty()) {
            return "redirect:/admin/products";
        }

        List<Category> categories = categoryService.findAll();
        model.addAttribute("product", productOpt.get());
        model.addAttribute("categories", categories);
        model.addAttribute("isEdit", true);
        return "admin/product-form";
    }

    @PostMapping("/products/edit/{id}")
    public String updateProduct(@PathVariable Long id,
                               @Valid @ModelAttribute Product product,
                               BindingResult result,
                               @RequestParam Long categoryId,
                               @RequestParam(required = false) String imageUrl,
                               HttpSession session,
                               Model model,
                               RedirectAttributes redirectAttributes) {

        if (!isAdmin(session)) {
            return "redirect:/auth/login";
        }

        if (result.hasErrors()) {
            List<Category> categories = categoryService.findAll();
            model.addAttribute("categories", categories);
            model.addAttribute("isEdit", true);
            return "admin/product-form";
        }

        Optional<Product> existingProductOpt = productService.findById(id);
        if (existingProductOpt.isEmpty()) {
            return "redirect:/admin/products";
        }

        Optional<Category> categoryOpt = categoryService.findById(categoryId);
        if (categoryOpt.isEmpty()) {
            model.addAttribute("error", "Invalid category selected");
            List<Category> categories = categoryService.findAll();
            model.addAttribute("categories", categories);
            model.addAttribute("isEdit", true);
            return "admin/product-form";
        }

        Product existingProduct = existingProductOpt.get();
        existingProduct.setName(product.getName());
        existingProduct.setDescription(product.getDescription());
        existingProduct.setPrice(product.getPrice());
        existingProduct.setStock(product.getStock());
        existingProduct.setCategory(categoryOpt.get());
        if (imageUrl != null && !imageUrl.trim().isEmpty()) {
            existingProduct.setImageUrl(imageUrl.trim());
        }

        productService.save(existingProduct);

        redirectAttributes.addFlashAttribute("success", "Product updated successfully!");
        return "redirect:/admin/products";
    }

    @PostMapping("/products/delete/{id}")
    public String deleteProduct(@PathVariable Long id, HttpSession session, RedirectAttributes redirectAttributes) {
        if (!isAdmin(session)) {
            return "redirect:/auth/login";
        }

        try {
            productService.deleteById(id);
            redirectAttributes.addFlashAttribute("success", "Product deleted successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Cannot delete product. It may be referenced in orders.");
        }

        return "redirect:/admin/products";
    }

    @GetMapping("/categories")
    public String manageCategories(HttpSession session, Model model) {
        if (!isAdmin(session)) {
            return "redirect:/auth/login";
        }

        List<Category> categories = categoryService.findAll();
        model.addAttribute("categories", categories);
        model.addAttribute("newCategory", new Category());
        return "admin/categories";
    }

    @PostMapping("/categories/new")
    public String createCategory(@Valid @ModelAttribute("newCategory") Category category,
                                BindingResult result,
                                HttpSession session,
                                Model model,
                                RedirectAttributes redirectAttributes) {

        if (!isAdmin(session)) {
            return "redirect:/auth/login";
        }

        if (result.hasErrors()) {
            List<Category> categories = categoryService.findAll();
            model.addAttribute("categories", categories);
            return "admin/categories";
        }

        try {
            categoryService.save(category);
            redirectAttributes.addFlashAttribute("success", "Category created successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Category name already exists!");
        }

        return "redirect:/admin/categories";
    }

    @PostMapping("/categories/delete/{id}")
    public String deleteCategory(@PathVariable Long id, HttpSession session, RedirectAttributes redirectAttributes) {
        if (!isAdmin(session)) {
            return "redirect:/auth/login";
        }

        try {
            // Check if category has products
            Optional<Category> categoryOpt = categoryService.findById(id);
            if (categoryOpt.isPresent()) {
                List<Product> products = productService.findByCategory(categoryOpt.get());
                if (!products.isEmpty()) {
                    redirectAttributes.addFlashAttribute("error", "Cannot delete category. It has " + products.size() + " products.");
                    return "redirect:/admin/categories";
                }
            }

            categoryService.deleteById(id);
            redirectAttributes.addFlashAttribute("success", "Category deleted successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Cannot delete category.");
        }

        return "redirect:/admin/categories";
    }

    @PostMapping("/orders/{id}/status")
    public String updateOrderStatus(@PathVariable Long id,
                                   @RequestParam String status,
                                   HttpSession session,
                                   RedirectAttributes redirectAttributes) {

        if (!isAdmin(session)) {
            return "redirect:/auth/login";
        }

        try {
            orderService.updateOrderStatus(id, status);
            redirectAttributes.addFlashAttribute("success", "Order status updated successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Failed to update order status.");
        }

        return "redirect:/admin/orders";
    }

    @GetMapping("/user-passwords")
    public String showUserPasswords(HttpSession session, Model model) {
        if (!isAdmin(session)) {
            return "redirect:/auth/login";
        }

        List<User> users = userService.findAll();
        model.addAttribute("users", users);
        return "admin/user-passwords";
    }
}