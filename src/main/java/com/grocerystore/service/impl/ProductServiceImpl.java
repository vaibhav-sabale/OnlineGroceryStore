package com.grocerystore.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.grocerystore.dao.ProductDAO;
import com.grocerystore.model.Category;
import com.grocerystore.model.Product;
import com.grocerystore.service.ProductService;

@Service
@Transactional(readOnly = true)
public class ProductServiceImpl implements ProductService {

	private final ProductDAO productDAO;

	public ProductServiceImpl(ProductDAO productDAO) {
		this.productDAO = productDAO;
	}

	@Override
	public List<Product> findAll() {
		return productDAO.findAll();
	}

	@Override
	public Optional<Product> findById(Long id) {
		return productDAO.findById(id);
	}

	@Override
	public List<Product> searchByName(String name) {
		return productDAO.findByNameContainingIgnoreCase(name);
	}

	@Override
	public List<Product> findByCategory(Category category) {
		return productDAO.findByCategory(category);
	}

	@Override
	@Transactional
	public Product save(Product product) {
		return productDAO.save(product);
	}

	@Override
	@Transactional
	public void deleteById(Long id) {
		productDAO.deleteById(id);
	}
}


