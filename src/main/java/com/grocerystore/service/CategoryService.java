package com.grocerystore.service;

import java.util.List;
import java.util.Optional;

import com.grocerystore.model.Category;

public interface CategoryService {
	List<Category> findAll();
	Optional<Category> findById(Long id);
	Category save(Category category);
	void deleteById(Long id);
}

