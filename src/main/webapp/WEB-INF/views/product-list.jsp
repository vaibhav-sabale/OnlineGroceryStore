<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Fresh Groceries - Premium Online Store</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/static/css/premium-style.css">
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
</head>
<body>
    <!-- Header -->
    <header class="header">
        <div class="container">
            <div class="header-content">
                <a href="${pageContext.request.contextPath}/" class="logo">FreshMart</a>
                
                <nav class="nav-links">
                    <a href="${pageContext.request.contextPath}/" class="nav-link">Home</a>
                    <a href="${pageContext.request.contextPath}/products" class="nav-link active">Products</a>
                    <c:if test="${not empty sessionScope.user}">
                        <a href="${pageContext.request.contextPath}/cart" class="nav-link">Cart</a>
                        <a href="${pageContext.request.contextPath}/orders" class="nav-link">Orders</a>
                    </c:if>
                </nav>

                <div class="user-info">
                    <c:choose>
                        <c:when test="${not empty sessionScope.user}">
                            <div class="user-avatar">${sessionScope.user.name.substring(0,1).toUpperCase()}</div>
                            <span>Hi, ${sessionScope.user.name}!</span>
                            <a href="${pageContext.request.contextPath}/auth/logout" class="btn btn-sm btn-secondary">Logout</a>
                        </c:when>
                        <c:otherwise>
                            <a href="${pageContext.request.contextPath}/auth/login" class="btn btn-sm btn-primary">Login</a>
                            <a href="${pageContext.request.contextPath}/auth/register" class="btn btn-sm btn-secondary">Register</a>
                        </c:otherwise>
                    </c:choose>
                </div>
            </div>
        </div>
    </header>

    <!-- Main Content -->
    <main class="container">
        <!-- Search and Filters -->
        <div class="search-filters">
            <form method="get" action="${pageContext.request.contextPath}/products" class="search-bar">
                <div class="search-input">
                    <input type="text" name="q" placeholder="Search for fresh groceries..." value="${searchQuery}" class="form-input">
                </div>
                
                <div class="category-filter">
                    <select name="categoryId" onchange="this.form.submit()" class="form-select">
                        <option value="">All Categories</option>
                        <c:forEach var="category" items="${categories}">
                            <option value="${category.id}" ${selectedCategory != null && selectedCategory.id == category.id ? 'selected' : ''}>
                                ${category.name}
                            </option>
                        </c:forEach>
                    </select>
                </div>
                
                <button type="submit" class="btn btn-primary">Search</button>
                <a href="${pageContext.request.contextPath}/products" class="btn btn-secondary">Clear</a>
            </form>
        </div>

        <!-- Category Header -->
        <c:if test="${selectedCategory != null}">
            <div class="mb-4">
                <h2>Fresh ${selectedCategory.name}</h2>
                <p class="text-secondary">Premium quality products delivered fresh to your doorstep</p>
            </div>
        </c:if>

        <!-- Products Grid -->
        <c:choose>
            <c:when test="${empty products}">
                <div class="text-center p-6">
                    <div style="font-size: 4rem; margin-bottom: 1rem;">🛒</div>
                    <h3>No products found</h3>
                    <p class="text-secondary">Try adjusting your search or browse different categories</p>
                    <a href="${pageContext.request.contextPath}/products" class="btn btn-primary mt-4">View All Products</a>
                </div>
            </c:when>
            <c:otherwise>
                <div class="product-grid">
                    <c:forEach var="product" items="${products}">
                        <div class="product-card">
                            <div class="product-image">
                                <c:choose>
                                    <c:when test="${not empty product.imageUrl}">
                                        <img src="${product.imageUrl}" alt="${product.name}" loading="lazy">
                                    </c:when>
                                    <c:otherwise>
                                        <div style="color: #9ca3af; font-size: 3rem;">📦</div>
                                    </c:otherwise>
                                </c:choose>
                                <c:if test="${product.stock > 0}">
                                    <div class="product-badge">In Stock</div>
                                </c:if>
                            </div>
                            
                            <div class="product-info">
                                <c:if test="${product.category != null}">
                                    <div class="product-category">${product.category.name}</div>
                                </c:if>
                                
                                <h3 class="product-name">${product.name}</h3>
                                <p class="product-description">${product.description}</p>
                                
                                <div class="product-price">
                                    <span class="price-current">₹<fmt:formatNumber value="${product.price}" pattern="#,##0.00"/></span>
                                </div>
                                
                                <div class="stock-info">
                                    <c:choose>
                                        <c:when test="${product.stock > 10}">
                                            <span class="stock-available">✓ ${product.stock} available</span>
                                        </c:when>
                                        <c:when test="${product.stock > 0}">
                                            <span class="stock-low">⚠ Only ${product.stock} left</span>
                                        </c:when>
                                        <c:otherwise>
                                            <span class="stock-out">✗ Out of stock</span>
                                        </c:otherwise>
                                    </c:choose>
                                </div>
                                
                                <div class="flex gap-2">
                                    <a href="${pageContext.request.contextPath}/products/${product.id}" class="btn btn-secondary btn-sm flex-1">
                                        View Details
                                    </a>
                                    <c:if test="${product.stock > 0 && not empty sessionScope.user}">
                                        <a href="${pageContext.request.contextPath}/cart/add/${product.id}" class="btn btn-primary btn-sm flex-1">
                                            Add to Cart
                                        </a>
                                    </c:if>
                                    <c:if test="${empty sessionScope.user}">
                                        <a href="${pageContext.request.contextPath}/auth/login" class="btn btn-primary btn-sm flex-1">
                                            Login to Buy
                                        </a>
                                    </c:if>
                                </div>
                            </div>
                        </div>
                    </c:forEach>
                </div>
            </c:otherwise>
        </c:choose>
    </main>

    <!-- Footer -->
    <footer style="margin-top: 4rem; padding: 2rem 0; background: var(--bg-primary); border-top: 1px solid var(--border-color);">
        <div class="container text-center">
            <p style="color: var(--text-secondary);">© 2024 FreshMart - Premium Online Grocery Store</p>
            <p style="color: var(--text-muted); font-size: 0.875rem;">Fresh groceries delivered to your doorstep</p>
        </div>
    </footer>

    <script>
        // Add smooth scrolling and interactions
        document.addEventListener('DOMContentLoaded', function() {
            // Add loading state to buttons
            const buttons = document.querySelectorAll('.btn');
            buttons.forEach(button => {
                button.addEventListener('click', function(e) {
                    if (this.href && !this.href.includes('#')) {
                        this.style.opacity = '0.7';
                        this.innerHTML = '<span class="spinner"></span> Loading...';
                    }
                });
            });

            // Add hover effects to product cards
            const productCards = document.querySelectorAll('.product-card');
            productCards.forEach(card => {
                card.addEventListener('mouseenter', function() {
                    this.style.transform = 'translateY(-8px)';
                });
                
                card.addEventListener('mouseleave', function() {
                    this.style.transform = 'translateY(-4px)';
                });
            });
        });
    </script>
</body>
</html>