package com.grocerystore.service.impl;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.grocerystore.dao.OrderDAO;
import com.grocerystore.dao.ProductDAO;
import com.grocerystore.exception.DeliverySlotUnavailableException;
import com.grocerystore.exception.InsufficientStockException;
import com.grocerystore.model.Cart;
import com.grocerystore.model.CartItem;
import com.grocerystore.model.DeliverySlot;
import com.grocerystore.model.Order;
import com.grocerystore.model.OrderItem;
import com.grocerystore.model.Product;
import com.grocerystore.model.User;
import com.grocerystore.service.DeliverySlotService;
import com.grocerystore.service.OrderService;

@Service
@Transactional
public class OrderServiceImpl implements OrderService {

	private final OrderDAO orderDAO;
	private final ProductDAO productDAO;
	private final DeliverySlotService deliverySlotService;

	public OrderServiceImpl(OrderDAO orderDAO, ProductDAO productDAO, DeliverySlotService deliverySlotService) {
		this.orderDAO = orderDAO;
		this.productDAO = productDAO;
		this.deliverySlotService = deliverySlotService;
	}

	@Override
	@Transactional(readOnly = true)
	public List<Order> findByUser(User user) {
		return orderDAO.findByUserOrderByOrderDateDesc(user);
	}

	@Override
	@Transactional(readOnly = true)
	public Optional<Order> findById(Long id) {
		return orderDAO.findById(id);
	}

	@Override
	public Order createOrderFromCart(User user, Cart cart, DeliverySlot deliverySlot) {
		// Validate stock availability
		for (CartItem cartItem : cart.getItems()) {
			Product product = cartItem.getProduct();
			if (product.getStock() < cartItem.getQuantity()) {
				throw new InsufficientStockException("Insufficient stock for product: " + product.getName());
			}
		}

		// Book delivery slot first
		if (!deliverySlotService.bookSlot(deliverySlot.getId())) {
			throw new DeliverySlotUnavailableException("Failed to book delivery slot");
		}

		// Create order
		Order order = new Order();
		order.setUser(user);
		order.setOrderDate(LocalDateTime.now());
		order.setStatus("PLACED");
		order.setDeliverySlot(deliverySlot);

		// Calculate total and create order items
		BigDecimal totalAmount = BigDecimal.ZERO;
		for (CartItem cartItem : cart.getItems()) {
			OrderItem orderItem = new OrderItem();
			orderItem.setOrder(order);
			orderItem.setProduct(cartItem.getProduct());
			orderItem.setQuantity(cartItem.getQuantity());
			orderItem.setPrice(cartItem.getPrice());

			order.getItems().add(orderItem);
			totalAmount = totalAmount.add(cartItem.getPrice().multiply(BigDecimal.valueOf(cartItem.getQuantity())));

			// Reduce stock
			Product product = cartItem.getProduct();
			product.setStock(product.getStock() - cartItem.getQuantity());
			productDAO.save(product);
		}

		order.setTotalAmount(totalAmount);
		return orderDAO.save(order);
	}

	@Override
	public void updateOrderStatus(Long orderId, String status) {
		Optional<Order> orderOpt = orderDAO.findById(orderId);
		if (orderOpt.isPresent()) {
			Order order = orderOpt.get();
			order.setStatus(status);
			orderDAO.save(order);
		}
	}


}


