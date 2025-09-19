package com.grocerystore.service;

import java.util.List;
import java.util.Optional;

import com.grocerystore.model.Category;
import com.grocerystore.model.Product;

public interface ProductService {
	List<Product> findAll();
	Optional<Product> findById(Long id);
	List<Product> searchByName(String name);
	List<Product> findByCategory(Category category);
	Product save(Product product);
	void deleteById(Long id);
}


