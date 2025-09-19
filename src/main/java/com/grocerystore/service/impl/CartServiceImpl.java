package com.grocerystore.service.impl;

import java.util.LinkedHashSet;
import java.util.Optional;
import java.util.Set;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.grocerystore.dao.CartDAO;
import com.grocerystore.model.Cart;
import com.grocerystore.model.CartItem;
import com.grocerystore.model.Product;
import com.grocerystore.model.User;
import com.grocerystore.service.CartService;

@Service
@Transactional
public class CartServiceImpl implements CartService {
	private final CartDAO cartDAO;

	public CartServiceImpl(CartDAO cartDAO) {
		this.cartDAO = cartDAO;
	}

	@Override
	@Transactional(readOnly = true)
	public Optional<Cart> getCartByUser(User user) {
		return cartDAO.findByUser(user);
	}

	@Override
	public Cart addToCart(User user, Product product, int quantity) {
		Cart cart = cartDAO.findByUser(user).orElseGet(() -> {
			Cart c = new Cart();
			c.setUser(user);
			return c;
		});
		Set<CartItem> items = cart.getItems();
		if (items == null) {
			items = new LinkedHashSet<>();
			cart.setItems(items);
		}
		CartItem existing = null;
		for (CartItem item : items) {
			if (item.getProduct() != null && item.getProduct().getId().equals(product.getId())) {
				existing = item;
				break;
			}
		}
		if (existing == null) {
			CartItem ci = new CartItem();
			ci.setCart(cart);
			ci.setProduct(product);
			ci.setQuantity(quantity);
			ci.setPrice(product.getPrice());
			items.add(ci);
		} else {
			existing.setQuantity(existing.getQuantity() + quantity);
		}
		return cartDAO.save(cart);
	}

	@Override
	public Cart removeFromCart(User user, Long cartItemId) {
		Cart cart = cartDAO.findByUser(user).orElseThrow();
		Set<CartItem> items = cart.getItems();
		CartItem toRemove = null;
		for (CartItem item : items) {
			if (cartItemId.equals(item.getId())) {
				toRemove = item;
				break;
			}
		}
		if (toRemove != null) {
			items.remove(toRemove);
		}
		return cartDAO.save(cart);
	}

	@Override
	public Cart updateCartItemQuantity(User user, Long cartItemId, int quantity) {
		Cart cart = cartDAO.findByUser(user).orElseThrow();
		Set<CartItem> items = cart.getItems();

		for (CartItem item : items) {
			if (cartItemId.equals(item.getId())) {
				if (quantity <= 0) {
					items.remove(item);
				} else {
					item.setQuantity(quantity);
				}
				break;
			}
		}

		return cartDAO.save(cart);
	}

	@Override
	public void clearCart(User user) {
		Cart cart = cartDAO.findByUser(user).orElseThrow();
		cart.getItems().clear();
		cartDAO.save(cart);
	}
}
