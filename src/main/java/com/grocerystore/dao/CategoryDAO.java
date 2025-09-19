package com.grocerystore.dao;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.grocerystore.model.Category;

public interface CategoryDAO extends JpaRepository<Category, Long> {
	Optional<Category> findByName(String name);
}


