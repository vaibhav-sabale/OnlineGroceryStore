<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>FreshMart - Premium Online Grocery Store</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/static/css/premium-style.css">
    <style>
        .hero {
            background: linear-gradient(135deg, var(--primary-color) 0%, var(--primary-dark) 100%);
            color: white;
            padding: 4rem 0;
            text-align: center;
            margin-bottom: 3rem;
        }
        
        .hero h1 {
            font-size: 3rem;
            margin-bottom: 1rem;
            font-weight: 700;
        }
        
        .hero p {
            font-size: 1.25rem;
            margin-bottom: 2rem;
            opacity: 0.9;
        }
        
        .features {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
            gap: 2rem;
            margin: 3rem 0;
        }
        
        .feature-card {
            text-align: center;
            padding: 2rem;
        }
        
        .feature-icon {
            font-size: 3rem;
            margin-bottom: 1rem;
        }
        
        .categories-preview {
            margin: 4rem 0;
        }
        
        .category-grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
            gap: 1.5rem;
            margin-top: 2rem;
        }
        
        .category-card {
            background: var(--bg-primary);
            border-radius: var(--radius-xl);
            padding: 2rem;
            text-align: center;
            box-shadow: var(--shadow-sm);
            border: 1px solid var(--border-light);
            transition: all 0.3s ease;
            text-decoration: none;
            color: inherit;
        }
        
        .category-card:hover {
            box-shadow: var(--shadow-lg);
            transform: translateY(-4px);
            text-decoration: none;
            color: inherit;
        }
        
        .category-icon {
            font-size: 2.5rem;
            margin-bottom: 1rem;
        }
        
        .stats {
            background: var(--bg-primary);
            padding: 3rem 0;
            margin: 4rem 0;
            border-radius: var(--radius-xl);
            box-shadow: var(--shadow-sm);
        }
        
        .stats-grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
            gap: 2rem;
            text-align: center;
        }
        
        .stat-number {
            font-size: 2.5rem;
            font-weight: 700;
            color: var(--primary-color);
            margin-bottom: 0.5rem;
        }
        
        .cta-section {
            background: linear-gradient(135deg, var(--success-color) 0%, #16a34a 100%);
            color: white;
            padding: 4rem 0;
            text-align: center;
            border-radius: var(--radius-xl);
            margin: 4rem 0;
        }
    </style>
</head>
<body>
    <!-- Header -->
    <header class="header">
        <div class="container">
            <div class="header-content">
                <a href="${pageContext.request.contextPath}/" class="logo">FreshMart</a>
                
                <nav class="nav-links">
                    <a href="${pageContext.request.contextPath}/" class="nav-link active">Home</a>
                    <a href="${pageContext.request.contextPath}/products" class="nav-link">Products</a>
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
                            <c:if test="${sessionScope.userRole == 'ADMIN'}">
                                <a href="${pageContext.request.contextPath}/admin/dashboard" class="btn btn-sm btn-success">Admin</a>
                            </c:if>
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

    <!-- Success Message -->
    <c:if test="${not empty success}">
        <div class="container">
            <div class="alert alert-success">
                <span>✅</span> ${success}
            </div>
        </div>
    </c:if>

    <!-- Hero Section -->
    <section class="hero">
        <div class="container">
            <h1>Fresh Groceries, Delivered Fast</h1>
            <p>Premium quality groceries delivered to your doorstep in minutes</p>
            <div class="flex gap-4 justify-center">
                <a href="${pageContext.request.contextPath}/products" class="btn btn-lg" style="background: white; color: var(--primary-color);">
                    🛒 Start Shopping
                </a>
                <c:if test="${empty sessionScope.user}">
                    <a href="${pageContext.request.contextPath}/auth/register" class="btn btn-lg btn-secondary">
                        Join FreshMart
                    </a>
                </c:if>
            </div>
        </div>
    </section>

    <!-- Features -->
    <section class="container">
        <div class="text-center mb-6">
            <h2>Why Choose FreshMart?</h2>
            <p style="color: var(--text-secondary);">Experience the best in online grocery shopping</p>
        </div>
        
        <div class="features">
            <div class="feature-card">
                <div class="feature-icon">🚚</div>
                <h3>Fast Delivery</h3>
                <p style="color: var(--text-secondary);">Get your groceries delivered in 30 minutes or less</p>
            </div>
            
            <div class="feature-card">
                <div class="feature-icon">🥬</div>
                <h3>Fresh Quality</h3>
                <p style="color: var(--text-secondary);">Hand-picked fresh produce and premium quality products</p>
            </div>
            
            <div class="feature-card">
                <div class="feature-icon">💰</div>
                <h3>Best Prices</h3>
                <p style="color: var(--text-secondary);">Competitive prices with regular discounts and offers</p>
            </div>
        </div>
    </section>

    <!-- Categories Preview -->
    <section class="container categories-preview">
        <div class="text-center mb-6">
            <h2>Shop by Category</h2>
            <p style="color: var(--text-secondary);">Explore our wide range of fresh products</p>
        </div>
        
        <div class="category-grid">
            <a href="${pageContext.request.contextPath}/products?categoryId=1" class="category-card">
                <div class="category-icon">🥕</div>
                <h4>Fruits & Vegetables</h4>
                <p style="color: var(--text-secondary); margin: 0;">Fresh & Organic</p>
            </a>
            
            <a href="${pageContext.request.contextPath}/products?categoryId=2" class="category-card">
                <div class="category-icon">🥛</div>
                <h4>Dairy & Eggs</h4>
                <p style="color: var(--text-secondary); margin: 0;">Farm Fresh</p>
            </a>
            
            <a href="${pageContext.request.contextPath}/products?categoryId=3" class="category-card">
                <div class="category-icon">🥩</div>
                <h4>Meat & Seafood</h4>
                <p style="color: var(--text-secondary); margin: 0;">Premium Quality</p>
            </a>
            
            <a href="${pageContext.request.contextPath}/products?categoryId=4" class="category-card">
                <div class="category-icon">🍞</div>
                <h4>Bakery</h4>
                <p style="color: var(--text-secondary); margin: 0;">Fresh Baked</p>
            </a>
            
            <a href="${pageContext.request.contextPath}/products?categoryId=5" class="category-card">
                <div class="category-icon">🥤</div>
                <h4>Beverages</h4>
                <p style="color: var(--text-secondary); margin: 0;">Refreshing Drinks</p>
            </a>
            
            <a href="${pageContext.request.contextPath}/products?categoryId=6" class="category-card">
                <div class="category-icon">🍿</div>
                <h4>Snacks</h4>
                <p style="color: var(--text-secondary); margin: 0;">Tasty Treats</p>
            </a>
        </div>
    </section>

    <!-- Stats -->
    <section class="container">
        <div class="stats">
            <div class="stats-grid">
                <div>
                    <div class="stat-number">10K+</div>
                    <p style="color: var(--text-secondary); margin: 0;">Happy Customers</p>
                </div>
                <div>
                    <div class="stat-number">500+</div>
                    <p style="color: var(--text-secondary); margin: 0;">Products</p>
                </div>
                <div>
                    <div class="stat-number">30min</div>
                    <p style="color: var(--text-secondary); margin: 0;">Delivery Time</p>
                </div>
                <div>
                    <div class="stat-number">24/7</div>
                    <p style="color: var(--text-secondary); margin: 0;">Support</p>
                </div>
            </div>
        </div>
    </section>

    <!-- CTA Section -->
    <section class="container">
        <div class="cta-section">
            <h2>Ready to Start Shopping?</h2>
            <p>Join thousands of satisfied customers and experience the convenience of FreshMart</p>
            <div class="flex gap-4 justify-center mt-4">
                <a href="${pageContext.request.contextPath}/products" class="btn btn-lg" style="background: white; color: var(--success-color);">
                    Browse Products
                </a>
                <c:if test="${empty sessionScope.user}">
                    <a href="${pageContext.request.contextPath}/auth/register" class="btn btn-lg btn-secondary">
                        Create Account
                    </a>
                </c:if>
            </div>
        </div>
    </section>

    <!-- Footer -->
    <footer style="margin-top: 4rem; padding: 3rem 0; background: var(--bg-primary); border-top: 1px solid var(--border-color);">
        <div class="container">
            <div style="display: grid; grid-template-columns: repeat(auto-fit, minmax(250px, 1fr)); gap: 2rem; margin-bottom: 2rem;">
                <div>
                    <h4 style="margin-bottom: 1rem;">FreshMart</h4>
                    <p style="color: var(--text-secondary); margin-bottom: 1rem;">Your trusted partner for fresh groceries and daily essentials.</p>
                    <div style="display: flex; gap: 1rem;">
                        <span style="font-size: 1.5rem;">📧</span>
                        <span style="font-size: 1.5rem;">📱</span>
                        <span style="font-size: 1.5rem;">🌐</span>
                    </div>
                </div>
                
                <div>
                    <h5 style="margin-bottom: 1rem;">Quick Links</h5>
                    <div style="display: flex; flex-direction: column; gap: 0.5rem;">
                        <a href="${pageContext.request.contextPath}/products" style="color: var(--text-secondary); text-decoration: none;">Products</a>
                        <a href="${pageContext.request.contextPath}/auth/register" style="color: var(--text-secondary); text-decoration: none;">Register</a>
                        <a href="#" style="color: var(--text-secondary); text-decoration: none;">About Us</a>
                        <a href="#" style="color: var(--text-secondary); text-decoration: none;">Contact</a>
                    </div>
                </div>
                
                <div>
                    <h5 style="margin-bottom: 1rem;">Categories</h5>
                    <div style="display: flex; flex-direction: column; gap: 0.5rem;">
                        <a href="${pageContext.request.contextPath}/products?categoryId=1" style="color: var(--text-secondary); text-decoration: none;">Fruits & Vegetables</a>
                        <a href="${pageContext.request.contextPath}/products?categoryId=2" style="color: var(--text-secondary); text-decoration: none;">Dairy & Eggs</a>
                        <a href="${pageContext.request.contextPath}/products?categoryId=5" style="color: var(--text-secondary); text-decoration: none;">Beverages</a>
                        <a href="${pageContext.request.contextPath}/products?categoryId=6" style="color: var(--text-secondary); text-decoration: none;">Snacks</a>
                    </div>
                </div>
            </div>
            
            <div style="text-align: center; padding-top: 2rem; border-top: 1px solid var(--border-color);">
                <p style="color: var(--text-secondary); margin: 0;">© 2024 FreshMart - Premium Online Grocery Store. All rights reserved.</p>
            </div>
        </div>
    </footer>

    <script>
        // Add smooth animations on scroll
        document.addEventListener('DOMContentLoaded', function() {
            const cards = document.querySelectorAll('.feature-card, .category-card');
            
            const observer = new IntersectionObserver((entries) => {
                entries.forEach(entry => {
                    if (entry.isIntersecting) {
                        entry.target.style.opacity = '1';
                        entry.target.style.transform = 'translateY(0)';
                    }
                });
            });
            
            cards.forEach(card => {
                card.style.opacity = '0';
                card.style.transform = 'translateY(20px)';
                card.style.transition = 'all 0.6s ease';
                observer.observe(card);
            });
        });
    </script>
</body>
</html>


