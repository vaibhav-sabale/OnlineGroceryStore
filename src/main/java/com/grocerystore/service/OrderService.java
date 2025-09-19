package com.grocerystore.service;

import java.util.List;
import java.util.Optional;

import com.grocerystore.model.Cart;
import com.grocerystore.model.DeliverySlot;
import com.grocerystore.model.Order;
import com.grocerystore.model.User;

public interface OrderService {
	List<Order> findByUser(User user);
	Optional<Order> findById(Long id);
	Order createOrderFromCart(User user, Cart cart, DeliverySlot deliverySlot);
	void updateOrderStatus(Long orderId, String status);
}

