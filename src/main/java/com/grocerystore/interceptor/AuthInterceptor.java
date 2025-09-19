package com.grocerystore.interceptor;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@Component
public class AuthInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String requestURI = request.getRequestURI();

        // Allow access to public pages
        if (isPublicPage(requestURI)) {
            return true;
        }

        // Check if user is authenticated
        HttpSession session = request.getSession(false);
        if (session != null && session.getAttribute("user") != null) {
            return true;
        }

        // Redirect to login page if not authenticated
        response.sendRedirect(request.getContextPath() + "/auth/login");
        return false;
    }

    private boolean isPublicPage(String requestURI) {
        return requestURI.equals("/") ||
               requestURI.equals("/auth/login") ||
               requestURI.equals("/auth/register") ||
               requestURI.startsWith("/auth/") ||
               requestURI.startsWith("/css/") ||
               requestURI.startsWith("/js/") ||
               requestURI.startsWith("/images/") ||
               requestURI.startsWith("/static/") ||
               requestURI.equals("/products") ||  // Allow browsing products without login
               requestURI.startsWith("/products/"); // Allow viewing product details
    }
}