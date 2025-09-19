package com.grocerystore.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.grocerystore.model.Order;
import com.grocerystore.model.User;

public interface OrderDAO extends JpaRepository<Order, Long> {
	
	List<Order> findByUserOrderByOrderDateDesc(User user);
}


