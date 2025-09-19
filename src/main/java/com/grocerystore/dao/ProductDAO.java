package com.grocerystore.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.grocerystore.model.Category;
import com.grocerystore.model.Product;

public interface ProductDAO extends JpaRepository<Product, Long> {
	List<Product> findByCategory(Category category);
	List<Product> findByNameContainingIgnoreCase(String name);
}


