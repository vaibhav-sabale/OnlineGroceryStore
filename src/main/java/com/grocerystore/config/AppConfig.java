package com.grocerystore.config;

import java.math.BigDecimal;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.grocerystore.dao.CategoryDAO;
import com.grocerystore.dao.ProductDAO;
import com.grocerystore.dao.UserDAO;
import com.grocerystore.model.Category;
import com.grocerystore.model.Product;

@Configuration
public class AppConfig {

	@Bean
	CommandLineRunner seedData(CategoryDAO categoryDAO, ProductDAO productDAO, UserDAO userDAO) {
		return args -> {
			if (userDAO.count() == 0) {
				com.grocerystore.model.User user = new com.grocerystore.model.User();
				user.setName("Demo User");
				user.setEmail("demo@example.com");
				user.setPassword("password");
				user.setAddress("123 Demo St");
				userDAO.save(user);
			}
			if (categoryDAO.count() == 0) {
				Category fruits = new Category();
				fruits.setName("Fruits");
				categoryDAO.save(fruits);

				Category vegetables = new Category();
				vegetables.setName("Vegetables");
				categoryDAO.save(vegetables);
			}

			if (productDAO.count() == 0) {
				Category fruits = categoryDAO.findByName("Fruits").orElse(null);
				Category vegetables = categoryDAO.findByName("Vegetables").orElse(null);

				if (fruits != null) {
					Product p1 = new Product();
					p1.setName("Apple");
					p1.setDescription("Fresh red apples");
					p1.setPrice(new BigDecimal("1.99"));
					p1.setStock(100);
					p1.setCategory(fruits);
					productDAO.save(p1);
				}

				if (vegetables != null) {
					Product p2 = new Product();
					p2.setName("Carrot");
					p2.setDescription("Organic carrots");
					p2.setPrice(new BigDecimal("0.99"));
					p2.setStock(200);
					p2.setCategory(vegetables);
					productDAO.save(p2);
				}
			}
		};
	}
}


