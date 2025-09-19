package com.grocerystore.exception;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.servlet.http.HttpServletRequest;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(InsufficientStockException.class)
    public String handleInsufficientStock(InsufficientStockException ex, RedirectAttributes redirectAttributes, HttpServletRequest request) {
        redirectAttributes.addFlashAttribute("error", ex.getMessage());

        // Redirect back to the referring page or cart
        String referer = request.getHeader("Referer");
        if (referer != null && referer.contains("/products/")) {
            return "redirect:" + referer;
        }
        return "redirect:/cart";
    }

    @ExceptionHandler(DeliverySlotUnavailableException.class)
    public String handleDeliverySlotUnavailable(DeliverySlotUnavailableException ex, RedirectAttributes redirectAttributes) {
        redirectAttributes.addFlashAttribute("error", ex.getMessage());
        return "redirect:/checkout";
    }

    @ExceptionHandler(Exception.class)
    public String handleGenericException(Exception ex, Model model, HttpServletRequest request) {
        model.addAttribute("error", "An unexpected error occurred. Please try again later.");
        model.addAttribute("errorCode", "INTERNAL_ERROR");
        model.addAttribute("requestUrl", request.getRequestURL().toString());

        // Log the exception (in a real application, use proper logging)
        ex.printStackTrace();

        return "error/500";
    }
}