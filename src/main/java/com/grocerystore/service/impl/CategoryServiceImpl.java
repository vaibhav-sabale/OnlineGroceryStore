package com.grocerystore.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.grocerystore.dao.CategoryDAO;
import com.grocerystore.model.Category;
import com.grocerystore.service.CategoryService;

@Service
@Transactional(readOnly = true)
public class CategoryServiceImpl implements CategoryService {

	private final CategoryDAO categoryDAO;

	public CategoryServiceImpl(CategoryDAO categoryDAO) {
		this.categoryDAO = categoryDAO;
	}

	@Override
	public List<Category> findAll() {
		return categoryDAO.findAll();
	}

	@Override
	public Optional<Category> findById(Long id) {
		return categoryDAO.findById(id);
	}

	@Override
	@Transactional
	public Category save(Category category) {
		return categoryDAO.save(category);
	}

	@Override
	@Transactional
	public void deleteById(Long id) {
		categoryDAO.deleteById(id);
	}
}


