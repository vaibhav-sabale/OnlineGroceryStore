package com.grocerystore.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import com.grocerystore.model.Order;
import com.grocerystore.model.User;
import com.grocerystore.service.OrderService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping
    public String orderHistory(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/auth/login";
        }

        try {
            List<Order> orders = orderService.findByUser(user);
            model.addAttribute("orders", orders);
            return "order-history";
        } catch (Exception e) {
            model.addAttribute("orders", java.util.Collections.emptyList());
            model.addAttribute("error", "Unable to load orders");
            return "order-history";
        }
    }

    @GetMapping("/{id}")
    public String orderDetail(@PathVariable Long id, HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/auth/login";
        }

        try {
            Optional<Order> orderOpt = orderService.findById(id);
            if (orderOpt.isEmpty()) {
                return "redirect:/orders";
            }

            Order order = orderOpt.get();
            
            // Ensure user can only view their own orders
            if (!order.getUser().getId().equals(user.getId())) {
                return "redirect:/orders";
            }

            model.addAttribute("order", order);
            return "order-detail";
            
        } catch (Exception e) {
            return "redirect:/orders";
        }
    }
}