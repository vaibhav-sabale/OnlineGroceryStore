package com.grocerystore.config;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.grocerystore.model.Category;
import com.grocerystore.model.Product;
import com.grocerystore.model.User;
import com.grocerystore.service.CategoryService;
import com.grocerystore.service.DeliverySlotService;
import com.grocerystore.service.ProductService;
import com.grocerystore.service.UserService;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserService userService;
    private final CategoryService categoryService;
    private final ProductService productService;
    private final DeliverySlotService deliverySlotService;

    public DataInitializer(UserService userService, CategoryService categoryService,
                          ProductService productService, DeliverySlotService deliverySlotService) {
        this.userService = userService;
        this.categoryService = categoryService;
        this.productService = productService;
        this.deliverySlotService = deliverySlotService;
    }

    @Override
    public void run(String... args) throws Exception {
        initializeData();
    }

    private void initializeData() {
        // Create admin user if not exists
        if (userService.findByEmail("admin@grocerystore.com").isEmpty()) {
            User admin = new User();
            admin.setName("Admin User");
            admin.setEmail("admin@grocerystore.com");
            admin.setPassword("admin123");
            admin.setRole("ADMIN");
            admin.setAddress("Admin Office, Grocery Store HQ");
            userService.register(admin);
            System.out.println("✅ Admin user created: admin@grocerystore.com / admin123");
        }

        // Create test user Nikhil if not exists
        if (userService.findByEmail("nikhil@test.com").isEmpty()) {
            User nikhil = new User();
            nikhil.setName("Nikhil");
            nikhil.setEmail("nikhil@test.com");
            nikhil.setPassword("nikhil123");
            nikhil.setRole("USER");
            nikhil.setAddress("123 Test Street, Mumbai, Maharashtra 400001");
            userService.register(nikhil);
            System.out.println("✅ Test user created: nikhil@test.com / nikhil123");
        }

        // Create sample categories if not exists
        if (categoryService.findAll().isEmpty()) {
            createSampleCategories();
            System.out.println("✅ Sample categories created");
        }

        // Create sample products if not exists
        if (productService.findAll().isEmpty()) {
            createSampleProducts();
            System.out.println("✅ Sample products created");
        }

        // Create delivery slots for next 7 days
        createDeliverySlots();
        System.out.println("✅ Delivery slots created for next 7 days");
    }

    private void createSampleCategories() {
        String[] categoryNames = {
            "Fruits & Vegetables", "Dairy & Eggs", "Meat & Seafood",
            "Bakery & Bread", "Beverages", "Snacks & Confectionery",
            "Household & Cleaning", "Personal Care", "Baby Care",
            "Frozen Foods", "Pantry Staples", "Health & Wellness"
        };

        for (String name : categoryNames) {
            Category category = new Category();
            category.setName(name);
            categoryService.save(category);
        }
    }

    private void createSampleProducts() {
        // Get all categories
        List<Category> allCategories = categoryService.findAll();

        Category fruits = allCategories.stream().filter(c -> c.getName().equals("Fruits & Vegetables")).findFirst().orElse(null);
        Category dairy = allCategories.stream().filter(c -> c.getName().equals("Dairy & Eggs")).findFirst().orElse(null);
        Category meat = allCategories.stream().filter(c -> c.getName().equals("Meat & Seafood")).findFirst().orElse(null);
        Category bakery = allCategories.stream().filter(c -> c.getName().equals("Bakery & Bread")).findFirst().orElse(null);
        Category beverages = allCategories.stream().filter(c -> c.getName().equals("Beverages")).findFirst().orElse(null);
        Category snacks = allCategories.stream().filter(c -> c.getName().equals("Snacks & Confectionery")).findFirst().orElse(null);
        Category household = allCategories.stream().filter(c -> c.getName().equals("Household & Cleaning")).findFirst().orElse(null);
        Category personalCare = allCategories.stream().filter(c -> c.getName().equals("Personal Care")).findFirst().orElse(null);
        Category babyCare = allCategories.stream().filter(c -> c.getName().equals("Baby Care")).findFirst().orElse(null);
        Category frozen = allCategories.stream().filter(c -> c.getName().equals("Frozen Foods")).findFirst().orElse(null);
        Category pantry = allCategories.stream().filter(c -> c.getName().equals("Pantry Staples")).findFirst().orElse(null);
        Category health = allCategories.stream().filter(c -> c.getName().equals("Health & Wellness")).findFirst().orElse(null);

        // FRUITS & VEGETABLES - Fresh Produce (35 products)
        if (fruits != null) {
            createProduct("Red Delicious Apples", "Fresh red apples - 1kg pack", new BigDecimal("120.00"), 50, fruits, "https://images.unsplash.com/photo-1560806887-1e4cd0b6cbd6?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Ripe Yellow Bananas", "Sweet bananas - 1 dozen", new BigDecimal("60.00"), 75, fruits, "https://images.unsplash.com/photo-1571771894821-ce9b6c11b08e?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Fresh Red Onions", "Premium onions - 1kg", new BigDecimal("40.00"), 100, fruits, "https://images.unsplash.com/photo-1508747703725-719777637510?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Vine Tomatoes", "Fresh red tomatoes - 1kg", new BigDecimal("80.00"), 85, fruits, "https://images.unsplash.com/photo-1546470427-e26264be0b0d?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Baby Spinach", "Fresh spinach leaves - 250g", new BigDecimal("45.00"), 40, fruits, "https://images.unsplash.com/photo-1576045057995-568f588f82fb?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Organic Carrots", "Fresh carrots - 500g", new BigDecimal("55.00"), 60, fruits, "https://images.unsplash.com/photo-1445282768818-728615cc910a?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Russet Potatoes", "Premium potatoes - 2kg", new BigDecimal("65.00"), 90, fruits, "https://images.unsplash.com/photo-1518977676601-b53f82aba655?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Green Bell Peppers", "Fresh capsicum - 500g", new BigDecimal("70.00"), 35, fruits, "https://images.unsplash.com/photo-1563565375-f3fdfdbefa83?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Fresh Lemons", "Juicy lemons - 500g", new BigDecimal("50.00"), 45, fruits, "https://images.unsplash.com/photo-1590502593747-42a4e0d4aae7?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("English Cucumber", "Fresh cucumber - 500g", new BigDecimal("35.00"), 55, fruits, "https://images.unsplash.com/photo-1449300079323-02e209d9d3a6?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Fresh Ginger", "Organic ginger - 200g", new BigDecimal("40.00"), 30, fruits, "https://images.unsplash.com/photo-1615485500704-8e990f9900f7?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Green Chilies", "Fresh green chilies - 100g", new BigDecimal("25.00"), 25, fruits, "https://images.unsplash.com/photo-1583454110551-21f2fa2afe61?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Fresh Broccoli", "Green broccoli - 500g", new BigDecimal("85.00"), 30, fruits, "https://images.unsplash.com/photo-1459411621453-7b03977f4bfc?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Cauliflower", "Fresh cauliflower - 1 piece", new BigDecimal("60.00"), 25, fruits, "https://images.unsplash.com/photo-1568584711271-946d4d46b7d8?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Fresh Cabbage", "Green cabbage - 1kg", new BigDecimal("45.00"), 40, fruits, "https://images.unsplash.com/photo-1594282486552-05b4d80fbb9f?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Sweet Corn", "Fresh corn - 4 pieces", new BigDecimal("80.00"), 35, fruits, "https://images.unsplash.com/photo-1551754655-cd27e38d2076?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Fresh Beetroot", "Red beetroot - 500g", new BigDecimal("50.00"), 45, fruits, "https://images.unsplash.com/photo-1570197788417-0e82375c9371?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Green Peas", "Fresh peas - 250g", new BigDecimal("70.00"), 20, fruits, "https://images.unsplash.com/photo-1587735243615-c03f25aaff15?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Fresh Mint", "Mint leaves - 100g", new BigDecimal("30.00"), 15, fruits, "https://images.unsplash.com/photo-1628556270448-4d4e4148e1b1?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Coriander Leaves", "Fresh coriander - 100g", new BigDecimal("25.00"), 20, fruits, "https://images.unsplash.com/photo-1583454110551-21f2fa2afe61?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Fresh Garlic", "Garlic bulbs - 250g", new BigDecimal("60.00"), 50, fruits, "https://images.unsplash.com/photo-1553978297-833d09932d31?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Red Bell Peppers", "Red capsicum - 500g", new BigDecimal("90.00"), 30, fruits, "https://images.unsplash.com/photo-1525607551316-4a8e16d1f9ba?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Fresh Okra", "Lady finger - 250g", new BigDecimal("55.00"), 25, fruits, "https://images.unsplash.com/photo-1631522797859-2c7c2b2e8c8b?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Bottle Gourd", "Fresh lauki - 1 piece", new BigDecimal("40.00"), 20, fruits, "https://images.unsplash.com/photo-1566385101042-1a0aa0c1268c?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Fresh Radish", "White radish - 500g", new BigDecimal("35.00"), 30, fruits, "https://images.unsplash.com/photo-1594282486552-05b4d80fbb9f?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            // Additional fruits and vegetables
            createProduct("Fresh Mangoes", "Alphonso mangoes - 1kg", new BigDecimal("200.00"), 30, fruits, "https://images.unsplash.com/photo-1553279768-865429fa0078?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Fresh Oranges", "Juicy oranges - 1kg", new BigDecimal("90.00"), 45, fruits, "https://images.unsplash.com/photo-1547036967-23d11aacaee0?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Fresh Grapes", "Green grapes - 500g", new BigDecimal("120.00"), 35, fruits, "https://images.unsplash.com/photo-1537640538966-79f369143f8f?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Fresh Pineapple", "Sweet pineapple - 1 piece", new BigDecimal("80.00"), 25, fruits, "https://images.unsplash.com/photo-1550258987-190a2d41a8ba?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Fresh Strawberries", "Sweet strawberries - 250g", new BigDecimal("180.00"), 20, fruits, "https://images.unsplash.com/photo-1464965911861-746a04b4bca6?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Fresh Kiwi", "Green kiwi - 6 pieces", new BigDecimal("150.00"), 25, fruits, "https://images.unsplash.com/photo-1585059895524-72359e06133a?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Fresh Pomegranate", "Red pomegranate - 2 pieces", new BigDecimal("140.00"), 30, fruits, "https://images.unsplash.com/photo-1553279768-865429fa0078?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Fresh Papaya", "Ripe papaya - 1 piece", new BigDecimal("60.00"), 40, fruits, "https://images.unsplash.com/photo-1571771894821-ce9b6c11b08e?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Fresh Watermelon", "Sweet watermelon - 2kg", new BigDecimal("80.00"), 20, fruits, "https://images.unsplash.com/photo-1571771894821-ce9b6c11b08e?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Fresh Avocado", "Ripe avocado - 2 pieces", new BigDecimal("200.00"), 15, fruits, "https://images.unsplash.com/photo-1523049673857-eb18f1d7b578?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
        }

        // DAIRY & EGGS - Fresh Dairy Products (20 products)
        if (dairy != null) {
            createProduct("Full Cream Milk", "Fresh milk - 1 liter", new BigDecimal("55.00"), 50, dairy, "https://images.unsplash.com/photo-1550583724-b2692b85b150?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Farm Fresh Eggs", "Free range eggs - 12 pieces", new BigDecimal("90.00"), 40, dairy, "https://images.unsplash.com/photo-1582722872445-44dc5f7e3c8f?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Fresh Paneer", "Cottage cheese - 250g", new BigDecimal("120.00"), 25, dairy, "https://images.unsplash.com/photo-1631452180519-c014fe946bc7?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Greek Yogurt", "Thick yogurt - 400g", new BigDecimal("85.00"), 30, dairy, "https://images.unsplash.com/photo-1488477181946-6428a0291777?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Cheddar Cheese", "Aged cheese - 200g", new BigDecimal("180.00"), 20, dairy, "https://images.unsplash.com/photo-1486297678162-eb2a19b0a32d?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Salted Butter", "Premium butter - 100g", new BigDecimal("95.00"), 35, dairy, "https://images.unsplash.com/photo-1589985270826-4b7bb135bc9d?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Fresh Cream", "Heavy cream - 200ml", new BigDecimal("75.00"), 20, dairy, "https://images.unsplash.com/photo-1563636619-e9143da7973b?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Mozzarella Cheese", "Fresh mozzarella - 200g", new BigDecimal("200.00"), 15, dairy, "https://images.unsplash.com/photo-1628088062854-d1870b4553da?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Toned Milk", "Low fat milk - 1 liter", new BigDecimal("50.00"), 60, dairy, "https://images.unsplash.com/photo-1550583724-b2692b85b150?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Buttermilk", "Fresh chaas - 500ml", new BigDecimal("40.00"), 25, dairy, "https://images.unsplash.com/photo-1553909489-cd47e0ef937f?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Cottage Cheese", "Fresh cottage cheese - 200g", new BigDecimal("110.00"), 20, dairy, "https://images.unsplash.com/photo-1631452180519-c014fe946bc7?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Sour Cream", "Thick sour cream - 200ml", new BigDecimal("120.00"), 15, dairy, "https://images.unsplash.com/photo-1563636619-e9143da7973b?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Ghee", "Pure desi ghee - 500ml", new BigDecimal("450.00"), 30, dairy, "https://images.unsplash.com/photo-1589985270826-4b7bb135bc9d?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Lassi", "Sweet lassi - 250ml", new BigDecimal("60.00"), 20, dairy, "https://images.unsplash.com/photo-1553909489-cd47e0ef937f?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Cheese Slices", "Processed cheese - 200g", new BigDecimal("150.00"), 25, dairy, "https://images.unsplash.com/photo-1486297678162-eb2a19b0a32d?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            // Additional dairy products
            createProduct("Organic Milk", "Organic whole milk - 1L", new BigDecimal("75.00"), 40, dairy, "https://images.unsplash.com/photo-1550583724-b2692b85b150?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Flavored Yogurt", "Strawberry yogurt - 200g", new BigDecimal("65.00"), 35, dairy, "https://images.unsplash.com/photo-1488477181946-6428a0291777?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Parmesan Cheese", "Grated parmesan - 100g", new BigDecimal("250.00"), 15, dairy, "https://images.unsplash.com/photo-1486297678162-eb2a19b0a32d?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Whipped Cream", "Fresh whipped cream - 250ml", new BigDecimal("95.00"), 20, dairy, "https://images.unsplash.com/photo-1563636619-e9143da7973b?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Condensed Milk", "Sweet condensed milk - 400g", new BigDecimal("85.00"), 30, dairy, "https://images.unsplash.com/photo-1550583724-b2692b85b150?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
        }

        // MEAT & SEAFOOD - Fresh Proteins (12 products)
        if (meat != null) {
            createProduct("Chicken Breast", "Boneless chicken - 500g", new BigDecimal("220.00"), 25, meat, "https://images.unsplash.com/photo-1604503468506-a8da13d82791?w=400&h=300&fit=crop&crop=center");
            createProduct("Mutton Curry Cut", "Fresh mutton - 500g", new BigDecimal("450.00"), 15, meat, "https://images.unsplash.com/photo-1529692236671-f1f6cf9683ba?w=400&h=300&fit=crop&crop=center");
            createProduct("Fish Fillet", "Boneless fish - 500g", new BigDecimal("280.00"), 20, meat, "https://images.unsplash.com/photo-1544943910-4c1dc44aab44?w=400&h=300&fit=crop&crop=center");
            createProduct("Large Prawns", "Fresh prawns - 250g", new BigDecimal("320.00"), 12, meat, "https://images.unsplash.com/photo-1565680018434-b513d5e5fd47?w=400&h=300&fit=crop&crop=center");
            createProduct("Chicken Drumsticks", "Fresh drumsticks - 500g", new BigDecimal("180.00"), 30, meat, "https://images.unsplash.com/photo-1598103442097-8b74394b95c6?w=400&h=300&fit=crop&crop=center");
            createProduct("Chicken Thighs", "Boneless thighs - 500g", new BigDecimal("200.00"), 25, meat, "https://images.unsplash.com/photo-1604503468506-a8da13d82791?w=400&h=300&fit=crop&crop=center");
            createProduct("Salmon Fillet", "Fresh salmon - 300g", new BigDecimal("450.00"), 10, meat, "https://images.unsplash.com/photo-1544943910-4c1dc44aab44?w=400&h=300&fit=crop&crop=center");
            createProduct("Chicken Wings", "Fresh wings - 500g", new BigDecimal("160.00"), 35, meat, "https://images.unsplash.com/photo-1598103442097-8b74394b95c6?w=400&h=300&fit=crop&crop=center");
            createProduct("Mutton Keema", "Ground mutton - 500g", new BigDecimal("480.00"), 12, meat, "https://images.unsplash.com/photo-1529692236671-f1f6cf9683ba?w=400&h=300&fit=crop&crop=center");
            createProduct("Whole Chicken", "Fresh whole chicken - 1kg", new BigDecimal("280.00"), 20, meat, "https://images.unsplash.com/photo-1598103442097-8b74394b95c6?w=400&h=300&fit=crop&crop=center");
            createProduct("Fish Curry Cut", "Mixed fish - 500g", new BigDecimal("250.00"), 18, meat, "https://images.unsplash.com/photo-1544943910-4c1dc44aab44?w=400&h=300&fit=crop&crop=center");
            createProduct("Crab", "Fresh crab - 500g", new BigDecimal("380.00"), 8, meat, "https://images.unsplash.com/photo-1565680018434-b513d5e5fd47?w=400&h=300&fit=crop&crop=center");
        }

        // BAKERY & BREAD - Fresh Baked Goods (12 products)
        if (bakery != null) {
            createProduct("Whole Wheat Bread", "Fresh bread loaf - 400g", new BigDecimal("35.00"), 50, bakery, "https://images.unsplash.com/photo-1509440159596-0249088772ff?w=400&h=300&fit=crop&crop=center");
            createProduct("Butter Croissants", "Flaky croissants - 4 pieces", new BigDecimal("120.00"), 20, bakery, "https://images.unsplash.com/photo-1555507036-ab794f4afe5a?w=400&h=300&fit=crop&crop=center");
            createProduct("Chocolate Muffins", "Fresh muffins - 6 pieces", new BigDecimal("180.00"), 15, bakery, "https://images.unsplash.com/photo-1486427944299-d1955d23e34d?w=400&h=300&fit=crop&crop=center");
            createProduct("Dinner Rolls", "Soft rolls - 8 pieces", new BigDecimal("65.00"), 30, bakery, "https://images.unsplash.com/photo-1549931319-a545dcf3bc73?w=400&h=300&fit=crop&crop=center");
            createProduct("Garlic Bread", "Herb garlic bread - 200g", new BigDecimal("85.00"), 25, bakery, "https://images.unsplash.com/photo-1571115764595-644a1f56a55c?w=400&h=300&fit=crop&crop=center");
            createProduct("Bagels", "Fresh bagels - 6 pieces", new BigDecimal("150.00"), 20, bakery, "https://images.unsplash.com/photo-1551024506-0bccd828d307?w=400&h=300&fit=crop&crop=center");
            createProduct("Pita Bread", "Soft pita - 6 pieces", new BigDecimal("80.00"), 25, bakery, "https://images.unsplash.com/photo-1509440159596-0249088772ff?w=400&h=300&fit=crop&crop=center");
            createProduct("Focaccia Bread", "Italian focaccia - 300g", new BigDecimal("140.00"), 15, bakery, "https://images.unsplash.com/photo-1549931319-a545dcf3bc73?w=400&h=300&fit=crop&crop=center");
            createProduct("Blueberry Muffins", "Fresh blueberry - 6 pieces", new BigDecimal("200.00"), 12, bakery, "https://images.unsplash.com/photo-1486427944299-d1955d23e34d?w=400&h=300&fit=crop&crop=center");
            createProduct("Sourdough Bread", "Artisan sourdough - 500g", new BigDecimal("180.00"), 18, bakery, "https://images.unsplash.com/photo-1509440159596-0249088772ff?w=400&h=300&fit=crop&crop=center");
            createProduct("Donuts", "Glazed donuts - 6 pieces", new BigDecimal("160.00"), 20, bakery, "https://images.unsplash.com/photo-1551024506-0bccd828d307?w=400&h=300&fit=crop&crop=center");
            createProduct("Baguette", "French baguette - 300g", new BigDecimal("90.00"), 22, bakery, "https://images.unsplash.com/photo-1509440159596-0249088772ff?w=400&h=300&fit=crop&crop=center");
        }

        // BEVERAGES - Drinks & Refreshments (25 products)
        if (beverages != null) {
            createProduct("Fresh Orange Juice", "100% pure juice - 1L", new BigDecimal("150.00"), 30, beverages, "https://images.unsplash.com/photo-1621506289937-a8e4df240d0b?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Mineral Water", "Premium water - 1L", new BigDecimal("20.00"), 100, beverages, "https://images.unsplash.com/photo-1559839734-2b71ea197ec2?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Green Tea", "Organic tea - 25 bags", new BigDecimal("120.00"), 45, beverages, "https://images.unsplash.com/photo-1556679343-c7306c1976bc?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Coconut Water", "Natural coconut water - 500ml", new BigDecimal("45.00"), 35, beverages, "https://images.unsplash.com/photo-1481671703460-040cb8a2d909?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Cold Coffee", "Ready to drink - 250ml", new BigDecimal("65.00"), 25, beverages, "https://images.unsplash.com/photo-1461023058943-07fcbe16d735?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Fresh Apple Juice", "Pure apple juice - 1L", new BigDecimal("140.00"), 20, beverages, "https://images.unsplash.com/photo-1621506289937-a8e4df240d0b?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Mango Juice", "Fresh mango juice - 1L", new BigDecimal("160.00"), 25, beverages, "https://images.unsplash.com/photo-1621506289937-a8e4df240d0b?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Lemonade", "Fresh lemonade - 500ml", new BigDecimal("50.00"), 40, beverages, "https://images.unsplash.com/photo-1523371683702-1b26d14d5329?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Energy Drink", "Sports energy drink - 250ml", new BigDecimal("80.00"), 30, beverages, "https://images.unsplash.com/photo-1544145945-f90425340c7e?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Sparkling Water", "Carbonated water - 500ml", new BigDecimal("35.00"), 50, beverages, "https://images.unsplash.com/photo-1559839734-2b71ea197ec2?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Black Tea", "Premium black tea - 25 bags", new BigDecimal("100.00"), 40, beverages, "https://images.unsplash.com/photo-1556679343-c7306c1976bc?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Herbal Tea", "Chamomile tea - 20 bags", new BigDecimal("140.00"), 25, beverages, "https://images.unsplash.com/photo-1556679343-c7306c1976bc?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Iced Tea", "Lemon iced tea - 500ml", new BigDecimal("60.00"), 35, beverages, "https://images.unsplash.com/photo-1556679343-c7306c1976bc?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Fruit Punch", "Mixed fruit punch - 1L", new BigDecimal("120.00"), 20, beverages, "https://images.unsplash.com/photo-1621506289937-a8e4df240d0b?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Soda Water", "Plain soda - 500ml", new BigDecimal("25.00"), 60, beverages, "https://images.unsplash.com/photo-1559839734-2b71ea197ec2?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Grape Juice", "Fresh grape juice - 1L", new BigDecimal("180.00"), 15, beverages, "https://images.unsplash.com/photo-1621506289937-a8e4df240d0b?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Buttermilk Drink", "Spiced chaas - 500ml", new BigDecimal("40.00"), 30, beverages, "https://images.unsplash.com/photo-1553909489-cd47e0ef937f?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Protein Shake", "Vanilla protein - 250ml", new BigDecimal("120.00"), 20, beverages, "https://images.unsplash.com/photo-1544145945-f90425340c7e?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            // Additional beverages
            createProduct("Fresh Lime Water", "Nimbu paani - 500ml", new BigDecimal("35.00"), 45, beverages, "https://images.unsplash.com/photo-1523371683702-1b26d14d5329?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Masala Chai", "Spiced tea - 250ml", new BigDecimal("30.00"), 50, beverages, "https://images.unsplash.com/photo-1556679343-c7306c1976bc?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Fresh Sugarcane Juice", "Pure sugarcane - 300ml", new BigDecimal("40.00"), 25, beverages, "https://images.unsplash.com/photo-1621506289937-a8e4df240d0b?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Almond Milk", "Unsweetened almond milk - 1L", new BigDecimal("180.00"), 30, beverages, "https://images.unsplash.com/photo-1550583724-b2692b85b150?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Oat Milk", "Creamy oat milk - 1L", new BigDecimal("200.00"), 25, beverages, "https://images.unsplash.com/photo-1550583724-b2692b85b150?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Kombucha", "Probiotic drink - 330ml", new BigDecimal("150.00"), 20, beverages, "https://images.unsplash.com/photo-1544145945-f90425340c7e?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Sports Drink", "Electrolyte drink - 500ml", new BigDecimal("70.00"), 35, beverages, "https://images.unsplash.com/photo-1544145945-f90425340c7e?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
        }

        // SNACKS & CONFECTIONERY - Treats & Snacks (30 products)
        if (snacks != null) {
            createProduct("Mixed Nuts", "Premium nuts - 200g", new BigDecimal("280.00"), 40, snacks, "https://images.unsplash.com/photo-1599599810769-bcde5a160d32?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Potato Chips", "Crispy chips - 150g", new BigDecimal("45.00"), 60, snacks, "https://images.unsplash.com/photo-1566478989037-eec170784d0b?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Dark Chocolate", "70% cocoa - 100g", new BigDecimal("150.00"), 25, snacks, "https://images.unsplash.com/photo-1511381939415-e44015466834?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Granola Bars", "Healthy bars - 6 pieces", new BigDecimal("120.00"), 35, snacks, "https://images.unsplash.com/photo-1571115764595-644a1f56a55c?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Cookies", "Chocolate chip - 200g", new BigDecimal("95.00"), 45, snacks, "https://images.unsplash.com/photo-1499636136210-6f4ee915583e?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Almonds", "Raw almonds - 250g", new BigDecimal("320.00"), 30, snacks, "https://images.unsplash.com/photo-1599599810769-bcde5a160d32?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Cashews", "Premium cashews - 200g", new BigDecimal("450.00"), 25, snacks, "https://images.unsplash.com/photo-1599599810769-bcde5a160d32?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Walnuts", "Fresh walnuts - 200g", new BigDecimal("380.00"), 20, snacks, "https://images.unsplash.com/photo-1599599810769-bcde5a160d32?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Popcorn", "Butter popcorn - 100g", new BigDecimal("60.00"), 50, snacks, "https://images.unsplash.com/photo-1578662996442-48f60103fc96?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Pretzels", "Salted pretzels - 150g", new BigDecimal("80.00"), 35, snacks, "https://images.unsplash.com/photo-1566478989037-eec170784d0b?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Trail Mix", "Nuts and dried fruits - 200g", new BigDecimal("250.00"), 30, snacks, "https://images.unsplash.com/photo-1599599810769-bcde5a160d32?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Protein Bars", "Chocolate protein - 6 pieces", new BigDecimal("180.00"), 25, snacks, "https://images.unsplash.com/photo-1571115764595-644a1f56a55c?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Crackers", "Whole wheat crackers - 200g", new BigDecimal("70.00"), 40, snacks, "https://images.unsplash.com/photo-1566478989037-eec170784d0b?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Gummy Bears", "Fruit gummies - 150g", new BigDecimal("90.00"), 45, snacks, "https://images.unsplash.com/photo-1582058091505-f87a2e55a40f?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Chocolate Bars", "Milk chocolate - 100g", new BigDecimal("120.00"), 50, snacks, "https://images.unsplash.com/photo-1511381939415-e44015466834?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Dried Fruits", "Mixed dried fruits - 200g", new BigDecimal("200.00"), 25, snacks, "https://images.unsplash.com/photo-1599599810769-bcde5a160d32?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Rice Cakes", "Plain rice cakes - 12 pieces", new BigDecimal("85.00"), 30, snacks, "https://images.unsplash.com/photo-1566478989037-eec170784d0b?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Energy Balls", "Date and nut balls - 6 pieces", new BigDecimal("140.00"), 20, snacks, "https://images.unsplash.com/photo-1571115764595-644a1f56a55c?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Corn Chips", "Nacho chips - 150g", new BigDecimal("65.00"), 40, snacks, "https://images.unsplash.com/photo-1566478989037-eec170784d0b?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Fruit Leather", "Natural fruit strips - 100g", new BigDecimal("110.00"), 25, snacks, "https://images.unsplash.com/photo-1582058091505-f87a2e55a40f?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            // Additional snacks
            createProduct("Pistachios", "Roasted pistachios - 200g", new BigDecimal("400.00"), 20, snacks, "https://images.unsplash.com/photo-1599599810769-bcde5a160d32?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Peanuts", "Salted peanuts - 250g", new BigDecimal("120.00"), 50, snacks, "https://images.unsplash.com/photo-1599599810769-bcde5a160d32?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Biscuits", "Digestive biscuits - 300g", new BigDecimal("85.00"), 40, snacks, "https://images.unsplash.com/photo-1499636136210-6f4ee915583e?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Wafers", "Cream wafers - 200g", new BigDecimal("75.00"), 35, snacks, "https://images.unsplash.com/photo-1499636136210-6f4ee915583e?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Namkeen Mix", "Spicy mix - 200g", new BigDecimal("90.00"), 30, snacks, "https://images.unsplash.com/photo-1566478989037-eec170784d0b?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Roasted Seeds", "Sunflower seeds - 150g", new BigDecimal("80.00"), 25, snacks, "https://images.unsplash.com/photo-1599599810769-bcde5a160d32?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Chocolate Wafers", "Crispy wafers - 150g", new BigDecimal("95.00"), 30, snacks, "https://images.unsplash.com/photo-1511381939415-e44015466834?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Muesli Bars", "Fruit and nut bars - 6 pieces", new BigDecimal("160.00"), 25, snacks, "https://images.unsplash.com/photo-1571115764595-644a1f56a55c?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Dates", "Medjool dates - 250g", new BigDecimal("180.00"), 20, snacks, "https://images.unsplash.com/photo-1599599810769-bcde5a160d32?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Raisins", "Golden raisins - 200g", new BigDecimal("150.00"), 30, snacks, "https://images.unsplash.com/photo-1599599810769-bcde5a160d32?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
        }

        // HOUSEHOLD & CLEANING - Home Essentials (15 products)
        if (household != null) {
            createProduct("Dish Soap", "Liquid soap - 500ml", new BigDecimal("85.00"), 50, household, "https://images.unsplash.com/photo-1563453392212-326f5e854473?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Laundry Detergent", "Concentrated - 1kg", new BigDecimal("180.00"), 30, household, "https://images.unsplash.com/photo-1558618666-fcd25c85cd64?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Toilet Paper", "Soft tissue - 8 rolls", new BigDecimal("120.00"), 40, household, "https://images.unsplash.com/photo-1584464491033-06628f3a6b7b?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("All-Purpose Cleaner", "Multi-surface - 750ml", new BigDecimal("95.00"), 25, household, "https://images.unsplash.com/photo-1563453392212-326f5e854473?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
        }

        // PERSONAL CARE - Health & Beauty
        if (personalCare != null) {
            createProduct("Shampoo", "Hair care - 400ml", new BigDecimal("180.00"), 30, personalCare, "https://cdn.pixabay.com/photo/2017/06/16/11/38/shampoo-2408756_1280.jpg");
            createProduct("Body Soap", "Moisturizing soap - 125g", new BigDecimal("65.00"), 45, personalCare, "https://cdn.pixabay.com/photo/2017/03/01/05/12/soap-2107702_1280.jpg");
            createProduct("Toothpaste", "Fluoride toothpaste - 100g", new BigDecimal("85.00"), 40, personalCare, "https://cdn.pixabay.com/photo/2017/06/02/18/24/toothpaste-2367029_1280.jpg");
        }

        // PANTRY STAPLES - Essential Ingredients (25 products)
        if (pantry != null) {
            createProduct("Basmati Rice", "Premium rice - 1kg", new BigDecimal("120.00"), 60, pantry, "https://images.unsplash.com/photo-1586201375761-83865001e31c?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Wheat Flour", "All-purpose flour - 1kg", new BigDecimal("45.00"), 80, pantry, "https://images.unsplash.com/photo-1574323347407-f5e1ad6d020b?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Cooking Oil", "Sunflower oil - 1L", new BigDecimal("140.00"), 35, pantry, "https://images.unsplash.com/photo-1474979266404-7eaacbcd87c5?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("White Sugar", "Refined sugar - 1kg", new BigDecimal("55.00"), 70, pantry, "https://images.unsplash.com/photo-1559181567-c3190ca9959b?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Brown Sugar", "Raw brown sugar - 500g", new BigDecimal("80.00"), 40, pantry, "https://images.unsplash.com/photo-1559181567-c3190ca9959b?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Rock Salt", "Pink rock salt - 1kg", new BigDecimal("60.00"), 50, pantry, "https://images.unsplash.com/photo-1472162314594-eca3c3d90df1?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Turmeric Powder", "Pure turmeric - 200g", new BigDecimal("80.00"), 45, pantry, "https://images.unsplash.com/photo-1615485500704-8e990f9900f7?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Red Chili Powder", "Spicy chili powder - 200g", new BigDecimal("90.00"), 40, pantry, "https://images.unsplash.com/photo-1583454110551-21f2fa2afe61?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Cumin Seeds", "Whole cumin - 100g", new BigDecimal("120.00"), 30, pantry, "https://images.unsplash.com/photo-1596040033229-a9821ebd058d?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Coriander Seeds", "Whole coriander - 100g", new BigDecimal("70.00"), 35, pantry, "https://images.unsplash.com/photo-1596040033229-a9821ebd058d?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Garam Masala", "Spice blend - 100g", new BigDecimal("150.00"), 25, pantry, "https://images.unsplash.com/photo-1596040033229-a9821ebd058d?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Black Pepper", "Whole peppercorns - 100g", new BigDecimal("200.00"), 20, pantry, "https://images.unsplash.com/photo-1596040033229-a9821ebd058d?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Olive Oil", "Extra virgin - 500ml", new BigDecimal("350.00"), 25, pantry, "https://images.unsplash.com/photo-1474979266404-7eaacbcd87c5?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Coconut Oil", "Virgin coconut oil - 500ml", new BigDecimal("280.00"), 30, pantry, "https://images.unsplash.com/photo-1474979266404-7eaacbcd87c5?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Honey", "Pure honey - 500g", new BigDecimal("220.00"), 35, pantry, "https://images.unsplash.com/photo-1559181567-c3190ca9959b?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Vinegar", "White vinegar - 500ml", new BigDecimal("45.00"), 40, pantry, "https://images.unsplash.com/photo-1474979266404-7eaacbcd87c5?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Soy Sauce", "Dark soy sauce - 200ml", new BigDecimal("85.00"), 30, pantry, "https://images.unsplash.com/photo-1474979266404-7eaacbcd87c5?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Tomato Ketchup", "Premium ketchup - 500g", new BigDecimal("95.00"), 45, pantry, "https://images.unsplash.com/photo-1474979266404-7eaacbcd87c5?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Pasta", "Whole wheat pasta - 500g", new BigDecimal("120.00"), 40, pantry, "https://images.unsplash.com/photo-1574323347407-f5e1ad6d020b?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Oats", "Rolled oats - 500g", new BigDecimal("85.00"), 50, pantry, "https://images.unsplash.com/photo-1574323347407-f5e1ad6d020b?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Quinoa", "Organic quinoa - 500g", new BigDecimal("280.00"), 25, pantry, "https://images.unsplash.com/photo-1586201375761-83865001e31c?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Lentils", "Mixed dal - 1kg", new BigDecimal("150.00"), 60, pantry, "https://images.unsplash.com/photo-1586201375761-83865001e31c?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Chickpeas", "Dried chickpeas - 500g", new BigDecimal("90.00"), 45, pantry, "https://images.unsplash.com/photo-1586201375761-83865001e31c?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Baking Powder", "Double acting - 100g", new BigDecimal("45.00"), 35, pantry, "https://images.unsplash.com/photo-1574323347407-f5e1ad6d020b?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Vanilla Extract", "Pure vanilla - 50ml", new BigDecimal("180.00"), 20, pantry, "https://images.unsplash.com/photo-1474979266404-7eaacbcd87c5?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
        }

        // HOUSEHOLD & CLEANING - Home Essentials (15 products)
        if (household != null) {
            createProduct("Dish Soap", "Liquid soap - 500ml", new BigDecimal("85.00"), 50, household, "https://images.unsplash.com/photo-1563453392212-326f5e854473?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Laundry Detergent", "Concentrated - 1kg", new BigDecimal("180.00"), 30, household, "https://images.unsplash.com/photo-1558618666-fcd25c85cd64?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Toilet Paper", "Soft tissue - 8 rolls", new BigDecimal("120.00"), 40, household, "https://images.unsplash.com/photo-1584464491033-06628f3a6b7b?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("All-Purpose Cleaner", "Multi-surface - 750ml", new BigDecimal("95.00"), 25, household, "https://images.unsplash.com/photo-1585421514738-01798e348b17?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Floor Cleaner", "Disinfectant floor cleaner - 1L", new BigDecimal("120.00"), 35, household, "https://images.unsplash.com/photo-1585421514738-01798e348b17?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Glass Cleaner", "Streak-free glass cleaner - 500ml", new BigDecimal("80.00"), 30, household, "https://images.unsplash.com/photo-1585421514738-01798e348b17?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Fabric Softener", "Floral fabric softener - 1L", new BigDecimal("140.00"), 25, household, "https://images.unsplash.com/photo-1558618666-fcd25c85cd64?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Bleach", "Disinfectant bleach - 500ml", new BigDecimal("70.00"), 20, household, "https://images.unsplash.com/photo-1585421514738-01798e348b17?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Sponges", "Kitchen sponges - 6 pieces", new BigDecimal("60.00"), 45, household, "https://images.unsplash.com/photo-1563453392212-326f5e854473?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Rubber Gloves", "Cleaning gloves - 1 pair", new BigDecimal("50.00"), 35, household, "https://images.unsplash.com/photo-1585421514738-01798e348b17?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Trash Bags", "Heavy duty bags - 30 pieces", new BigDecimal("90.00"), 40, household, "https://images.unsplash.com/photo-1584464491033-06628f3a6b7b?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Paper Towels", "Absorbent towels - 6 rolls", new BigDecimal("150.00"), 30, household, "https://images.unsplash.com/photo-1584464491033-06628f3a6b7b?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Air Freshener", "Room freshener - 300ml", new BigDecimal("120.00"), 25, household, "https://images.unsplash.com/photo-1585421514738-01798e348b17?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Aluminum Foil", "Kitchen foil - 25m roll", new BigDecimal("80.00"), 35, household, "https://images.unsplash.com/photo-1584464491033-06628f3a6b7b?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Plastic Wrap", "Food wrap - 100m roll", new BigDecimal("70.00"), 40, household, "https://images.unsplash.com/photo-1584464491033-06628f3a6b7b?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
        }

        // PERSONAL CARE - Health & Beauty (15 products)
        if (personalCare != null) {
            createProduct("Shampoo", "Hair care - 400ml", new BigDecimal("180.00"), 30, personalCare, "https://images.unsplash.com/photo-1556228453-efd6c1ff04f6?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Body Soap", "Moisturizing soap - 125g", new BigDecimal("65.00"), 45, personalCare, "https://images.unsplash.com/photo-1584464491033-06628f3a6b7b?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Toothpaste", "Fluoride toothpaste - 100g", new BigDecimal("85.00"), 40, personalCare, "https://images.unsplash.com/photo-1607613009820-a29f7bb81c04?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Conditioner", "Hair conditioner - 400ml", new BigDecimal("200.00"), 25, personalCare, "https://images.unsplash.com/photo-1556228453-efd6c1ff04f6?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Body Lotion", "Moisturizing lotion - 300ml", new BigDecimal("150.00"), 30, personalCare, "https://images.unsplash.com/photo-1556228453-efd6c1ff04f6?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Face Wash", "Gentle face cleanser - 150ml", new BigDecimal("120.00"), 35, personalCare, "https://images.unsplash.com/photo-1556228453-efd6c1ff04f6?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Deodorant", "Roll-on deodorant - 50ml", new BigDecimal("90.00"), 40, personalCare, "https://images.unsplash.com/photo-1556228453-efd6c1ff04f6?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Toothbrush", "Soft bristle brush - 1 piece", new BigDecimal("45.00"), 50, personalCare, "https://images.unsplash.com/photo-1607613009820-a29f7bb81c04?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Mouthwash", "Antiseptic mouthwash - 250ml", new BigDecimal("110.00"), 25, personalCare, "https://images.unsplash.com/photo-1607613009820-a29f7bb81c04?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Hand Cream", "Moisturizing hand cream - 100ml", new BigDecimal("80.00"), 30, personalCare, "https://images.unsplash.com/photo-1556228453-efd6c1ff04f6?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Sunscreen", "SPF 50 sunscreen - 100ml", new BigDecimal("250.00"), 20, personalCare, "https://images.unsplash.com/photo-1556228453-efd6c1ff04f6?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Razor", "Safety razor - 1 piece", new BigDecimal("120.00"), 25, personalCare, "https://images.unsplash.com/photo-1607613009820-a29f7bb81c04?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Shaving Cream", "Moisturizing shave cream - 200ml", new BigDecimal("140.00"), 20, personalCare, "https://images.unsplash.com/photo-1607613009820-a29f7bb81c04?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Hair Oil", "Coconut hair oil - 200ml", new BigDecimal("160.00"), 25, personalCare, "https://images.unsplash.com/photo-1556228453-efd6c1ff04f6?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
            createProduct("Lip Balm", "Moisturizing lip balm - 4g", new BigDecimal("60.00"), 35, personalCare, "https://images.unsplash.com/photo-1556228453-efd6c1ff04f6?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&w=400&q=80");
        }

        // FROZEN FOODS - Frozen Items (10 products)
        if (frozen != null) {
            createProduct("Frozen Peas", "Green peas - 500g", new BigDecimal("80.00"), 30, frozen, "https://images.unsplash.com/photo-1587735243615-c03f25aaff15?w=400&h=300&fit=crop&crop=center");
            createProduct("Frozen Corn", "Sweet corn kernels - 500g", new BigDecimal("90.00"), 25, frozen, "https://images.unsplash.com/photo-1551754655-cd27e38d2076?w=400&h=300&fit=crop&crop=center");
            createProduct("Ice Cream", "Vanilla ice cream - 1L", new BigDecimal("180.00"), 20, frozen, "https://images.unsplash.com/photo-1563805042-7684c019e1cb?w=400&h=300&fit=crop&crop=center");
            createProduct("Frozen Berries", "Mixed berries - 300g", new BigDecimal("220.00"), 15, frozen, "https://images.unsplash.com/photo-1506905925346-21bda4d32df4?w=400&h=300&fit=crop&crop=center");
            createProduct("Frozen Pizza", "Margherita pizza - 400g", new BigDecimal("280.00"), 18, frozen, "https://images.unsplash.com/photo-1513104890138-7c749659a591?w=400&h=300&fit=crop&crop=center");
            createProduct("Frozen Chicken", "Chicken nuggets - 500g", new BigDecimal("320.00"), 12, frozen, "https://images.unsplash.com/photo-1598103442097-8b74394b95c6?w=400&h=300&fit=crop&crop=center");
            createProduct("Frozen Vegetables", "Mixed vegetables - 1kg", new BigDecimal("120.00"), 25, frozen, "https://images.unsplash.com/photo-1587735243615-c03f25aaff15?w=400&h=300&fit=crop&crop=center");
            createProduct("Frozen Fish", "Fish fillets - 500g", new BigDecimal("350.00"), 10, frozen, "https://images.unsplash.com/photo-1544943910-4c1dc44aab44?w=400&h=300&fit=crop&crop=center");
            createProduct("Frozen Parathas", "Wheat parathas - 5 pieces", new BigDecimal("120.00"), 30, frozen, "https://images.unsplash.com/photo-1509440159596-0249088772ff?w=400&h=300&fit=crop&crop=center");
            createProduct("Frozen Samosas", "Vegetable samosas - 12 pieces", new BigDecimal("150.00"), 20, frozen, "https://images.unsplash.com/photo-1601050690597-df0568f70950?w=400&h=300&fit=crop&crop=center");
        }
    }

    private void createProduct(String name, String description, BigDecimal price, int stock, Category category, String imageUrl) {
        Product product = new Product();
        product.setName(name);
        product.setDescription(description);
        product.setPrice(price);
        product.setStock(stock);
        product.setCategory(category);
        product.setImageUrl(imageUrl);
        productService.save(product);
    }

    private void createDeliverySlots() {
        LocalDate today = LocalDate.now();
        LocalDate endDate = today.plusDays(6);

        // First, cleanup any duplicate slots
        int duplicatesRemoved = deliverySlotService.cleanupDuplicateSlots();
        if (duplicatesRemoved > 0) {
            System.out.println("🧹 Cleaned up " + duplicatesRemoved + " duplicate delivery slots");
        }

        // Check if slots already exist for the date range
        if (deliverySlotService.slotsExistForDateRange(today, endDate)) {
            System.out.println("✅ Delivery slots already exist for the next 7 days - skipping creation");
            return;
        }

        System.out.println("📅 Creating delivery slots for next 7 days...");
        int slotsCreated = 0;

        for (int day = 0; day < 7; day++) {
            LocalDate slotDate = today.plusDays(day);

            try {
                // Morning slot
                deliverySlotService.createSlotSafely(slotDate, "09:00", "12:00", 5);
                slotsCreated++;

                // Afternoon slot
                deliverySlotService.createSlotSafely(slotDate, "14:00", "17:00", 5);
                slotsCreated++;

                // Evening slot
                deliverySlotService.createSlotSafely(slotDate, "18:00", "21:00", 5);
                slotsCreated++;
            } catch (Exception e) {
                System.err.println("⚠️ Error creating slots for " + slotDate + ": " + e.getMessage());
                // Continue with next day instead of failing completely
            }
        }

        System.out.println("✅ Created " + slotsCreated + " delivery slots successfully");
    }
}