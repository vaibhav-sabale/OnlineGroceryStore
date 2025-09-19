package com.grocerystore.dao;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.grocerystore.model.Cart;
import com.grocerystore.model.User;

public interface CartDAO extends JpaRepository<Cart, Long> {
	Optional<Cart> findByUser(User user);
}


