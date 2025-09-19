package com.grocerystore.service;

import java.util.Optional;

import com.grocerystore.model.Cart;
import com.grocerystore.model.Product;
import com.grocerystore.model.User;

public interface CartService {
	Optional<Cart> getCartByUser(User user);
	Cart addToCart(User user, Product product, int quantity);
	Cart removeFromCart(User user, Long cartItemId);
	Cart updateCartItemQuantity(User user, Long cartItemId, int quantity);
	void clearCart(User user);
}
