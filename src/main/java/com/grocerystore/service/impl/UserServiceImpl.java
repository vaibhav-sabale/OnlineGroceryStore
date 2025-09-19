package com.grocerystore.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.grocerystore.dao.UserDAO;
import com.grocerystore.model.User;
import com.grocerystore.service.UserService;

@Service
@Transactional
public class UserServiceImpl implements UserService {

	private final UserDAO userDAO;
	private final BCryptPasswordEncoder passwordEncoder;

	public UserServiceImpl(UserDAO userDAO) {
		this.userDAO = userDAO;
		this.passwordEncoder = new BCryptPasswordEncoder();
	}

	@Override
	public User register(User user) {
		// Hash the password before saving
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		return userDAO.save(user);
	}

	@Override
	public Optional<User> findByEmail(String email) {
		return userDAO.findByEmail(email);
	}

	@Override
	public boolean authenticate(String email, String password) {
		Optional<User> userOpt = findByEmail(email);
		if (userOpt.isPresent()) {
			User user = userOpt.get();
			return passwordEncoder.matches(password, user.getPassword());
		}
		return false;
	}

	@Override
	public Optional<User> login(String email, String password) {
		if (authenticate(email, password)) {
			return findByEmail(email);
		}
		return Optional.empty();
	}

	@Override
	public List<User> findAll() {
		return userDAO.findAll();
	}
}


