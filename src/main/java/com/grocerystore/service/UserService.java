package com.grocerystore.service;

import java.util.List;
import java.util.Optional;

import com.grocerystore.model.User;

public interface UserService {
	User register(User user);
	Optional<User> findByEmail(String email);
	boolean authenticate(String email, String password);
	Optional<User> login(String email, String password);
	List<User> findAll();
}


