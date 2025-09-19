package com.grocerystore.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.grocerystore.model.Cart;
import com.grocerystore.model.DeliverySlot;
import com.grocerystore.model.Order;
import com.grocerystore.model.User;
import com.grocerystore.service.CartService;
import com.grocerystore.service.DeliverySlotService;
import com.grocerystore.service.OrderService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/checkout")
public class CheckoutController {

    private final CartService cartService;
    private final OrderService orderService;
    private final DeliverySlotService deliverySlotService;

    public CheckoutController(CartService cartService, OrderService orderService, DeliverySlotService deliverySlotService) {
        this.cartService = cartService;
        this.orderService = orderService;
        this.deliverySlotService = deliverySlotService;
    }

    @GetMapping
    public String showCheckout(HttpSession session, Model model, RedirectAttributes redirectAttributes) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/auth/login";
        }

        Optional<Cart> cartOpt = cartService.getCartByUser(user);
        if (cartOpt.isEmpty() || cartOpt.get().getItems().isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Your cart is empty");
            return "redirect:/cart";
        }

        Cart cart = cartOpt.get();
        List<DeliverySlot> availableSlots = deliverySlotService.getAvailableSlotsForNext7Days();

        model.addAttribute("cart", cart);
        model.addAttribute("deliverySlots", availableSlots);
        return "checkout";
    }

    @PostMapping("/confirm")
    public String confirmOrder(@RequestParam Long deliverySlotId,
                              HttpSession session,
                              RedirectAttributes redirectAttributes) {

        // Get user from session
        User user = (User) session.getAttribute("user");
        if (user == null) {
            redirectAttributes.addFlashAttribute("error", "Please login to place an order");
            return "redirect:/auth/login";
        }

        Optional<Cart> cartOpt = cartService.getCartByUser(user);
        if (cartOpt.isEmpty() || cartOpt.get().getItems().isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Your cart is empty. Please add items before checkout.");
            return "redirect:/cart";
        }

        Optional<DeliverySlot> slotOpt = deliverySlotService.findById(deliverySlotId);
        if (slotOpt.isEmpty() || !slotOpt.get().isAvailable()) {
            redirectAttributes.addFlashAttribute("error", "Selected delivery slot is not available. Please choose another slot.");
            return "redirect:/checkout";
        }

        try {
            Cart cart = cartOpt.get();
            DeliverySlot deliverySlot = slotOpt.get();

            // Create order
            Order order = orderService.createOrderFromCart(user, cart, deliverySlot);

            // Clear cart after successful order
            cartService.clearCart(user);

            // Store order ID in session for success page
            session.setAttribute("lastOrderId", order.getId());
            session.setAttribute("orderSuccess", true);
            
            return "redirect:/checkout/success";

        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", 
                "We couldn't process your order right now. Please try again.");
            return "redirect:/checkout";
        }
    }

    @GetMapping("/success")
    public String orderSuccess(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/auth/login";
        }

        // Get order information from session
        Long lastOrderId = (Long) session.getAttribute("lastOrderId");
        Boolean orderSuccess = (Boolean) session.getAttribute("orderSuccess");
        
        if (lastOrderId == null || orderSuccess == null) {
            return "redirect:/orders";
        }

        // Get the order details
        Optional<Order> orderOpt = orderService.findById(lastOrderId);
        if (orderOpt.isPresent()) {
            Order order = orderOpt.get();
            model.addAttribute("orderId", order.getId());
            model.addAttribute("orderTotal", order.getTotalAmount());
            model.addAttribute("successMessage", "Order placed successfully! Order ID: " + order.getId());
        }

        // Clear the session attributes
        session.removeAttribute("lastOrderId");
        session.removeAttribute("orderSuccess");
        
        return "order-success-simple";
    }
}