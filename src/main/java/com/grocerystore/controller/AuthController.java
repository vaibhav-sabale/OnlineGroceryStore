package com.grocerystore.controller;

import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.grocerystore.model.User;
import com.grocerystore.service.UserService;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/auth")
public class AuthController {

	private final UserService userService;

	public AuthController(UserService userService) {
		this.userService = userService;
	}

	@GetMapping("/register")
	public String showRegistrationForm(Model model) {
		model.addAttribute("user", new User());
		return "auth/register";
	}

	@PostMapping("/register")
	public String register(@Valid @ModelAttribute("user") User user,
						  BindingResult result,
						  Model model,
						  RedirectAttributes redirectAttributes) {

		if (result.hasErrors()) {
			return "auth/register";
		}

		// Check if email already exists
		if (userService.findByEmail(user.getEmail()).isPresent()) {
			model.addAttribute("error", "Email already exists");
			return "auth/register";
		}

		try {
			userService.register(user);
			redirectAttributes.addFlashAttribute("success", "Registration successful! Please login.");
			return "redirect:/auth/login";
		} catch (Exception e) {
			model.addAttribute("error", "Registration failed. Please try again.");
			return "auth/register";
		}
	}

	@GetMapping("/login")
	public String showLoginForm(Model model) {
		return "auth/login";
	}

	@PostMapping("/login")
	public String login(String email,
					   String password,
					   HttpSession session,
					   Model model,
					   RedirectAttributes redirectAttributes) {

		if (email == null || email.trim().isEmpty() || password == null || password.trim().isEmpty()) {
			model.addAttribute("error", "Email and password are required");
			return "auth/login";
		}

		Optional<User> userOpt = userService.login(email.trim(), password);

		if (userOpt.isPresent()) {
			User user = userOpt.get();
			session.setAttribute("user", user);
			session.setAttribute("userId", user.getId());
			session.setAttribute("userRole", user.getRole());

			// Redirect based on role
			if ("ADMIN".equals(user.getRole())) {
				return "redirect:/admin/dashboard";
			} else {
				return "redirect:/products";
			}
		} else {
			model.addAttribute("error", "Invalid email or password");
			return "auth/login";
		}
	}

	@GetMapping("/logout")
	public String logout(HttpSession session, RedirectAttributes redirectAttributes) {
		session.invalidate();
		redirectAttributes.addFlashAttribute("success", "You have been logged out successfully");
		return "redirect:/";
	}
}