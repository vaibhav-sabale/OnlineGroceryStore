<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
    <title>${product.name} - Online Grocery Store</title>
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; }
        .header { display: flex; justify-content: space-between; align-items: center; margin-bottom: 20px; }
        .user-info { background-color: #f8f9fa; padding: 10px; border-radius: 4px; }
        .nav-links { margin-bottom: 20px; }
        .nav-links a { margin-right: 15px; text-decoration: none; color: #007bff; }
        .nav-links a:hover { text-decoration: underline; }
        .product-detail { max-width: 800px; margin: 0 auto; }
        .product-info { display: grid; grid-template-columns: 1fr 1fr; gap: 30px; margin-bottom: 30px; }
        .product-image { background-color: #f8f9fa; height: 300px; display: flex; align-items: center; justify-content: center; border-radius: 8px; }
        .product-details h1 { margin: 0 0 15px 0; color: #333; }
        .product-details .price { font-size: 24px; font-weight: bold; color: #007bff; margin: 15px 0; }
        .product-details .stock { margin: 10px 0; padding: 8px; border-radius: 4px; }
        .product-details .in-stock { background-color: #d4edda; color: #155724; }
        .product-details .out-of-stock { background-color: #f8d7da; color: #721c24; }
        .product-details .category { background-color: #e9ecef; padding: 5px 12px; border-radius: 15px; font-size: 14px; color: #495057; display: inline-block; margin: 10px 0; }
        .product-details .description { margin: 20px 0; line-height: 1.6; color: #666; }
        .add-to-cart { margin-top: 20px; }
        .add-to-cart form { display: flex; gap: 10px; align-items: center; }
        .add-to-cart input[type="number"] { width: 80px; padding: 8px; border: 1px solid #ddd; border-radius: 4px; }
        .add-to-cart button { background-color: #28a745; color: white; padding: 10px 20px; border: none; border-radius: 4px; cursor: pointer; font-size: 16px; }
        .add-to-cart button:hover { background-color: #218838; }
        .add-to-cart button:disabled { background-color: #6c757d; cursor: not-allowed; }
        .back-link { margin-top: 30px; }
        .back-link a { background-color: #6c757d; color: white; padding: 10px 20px; text-decoration: none; border-radius: 4px; }
        .back-link a:hover { background-color: #5a6268; }
        .alert { padding: 10px; margin: 10px 0; border-radius: 4px; }
        .alert-success { background-color: #d4edda; color: #155724; border: 1px solid #c3e6cb; }
        .alert-error { background-color: #f8d7da; color: #721c24; border: 1px solid #f5c6cb; }
    </style>
</head>
<body>
    <div class="header">
        <h1>Online Grocery Store</h1>
        <div class="user-info">
            <c:choose>
                <c:when test="${not empty sessionScope.user}">
                    Welcome, ${sessionScope.user.name}! | 
                    <a href="${pageContext.request.contextPath}/cart">Cart</a> |
                    <a href="${pageContext.request.contextPath}/auth/logout">Logout</a>
                </c:when>
                <c:otherwise>
                    <a href="${pageContext.request.contextPath}/auth/login">Login</a> |
                    <a href="${pageContext.request.contextPath}/auth/register">Register</a>
                </c:otherwise>
            </c:choose>
        </div>
    </div>

    <div class="nav-links">
        <a href="${pageContext.request.contextPath}/">Home</a>
        <a href="${pageContext.request.contextPath}/products">All Products</a>
        <c:if test="${not empty sessionScope.user}">
            <a href="${pageContext.request.contextPath}/orders">My Orders</a>
        </c:if>
    </div>

    <c:if test="${not empty success}">
        <div class="alert alert-success">${success}</div>
    </c:if>
    
    <c:if test="${not empty error}">
        <div class="alert alert-error">${error}</div>
    </c:if>

    <c:choose>
        <c:when test="${product != null}">
            <div class="product-detail">
                <div class="product-info">
                    <div class="product-image">
                        <c:choose>
                            <c:when test="${not empty product.imageUrl}">
                                <img src="${product.imageUrl}" alt="${product.name}" style="width: 100%; height: 100%; object-fit: cover; border-radius: 8px;" onerror="this.style.display='none'; this.nextElementSibling.style.display='flex';">
                                <div style="display: none; width: 100%; height: 100%; align-items: center; justify-content: center; background-color: #f8f9fa; color: #666; border-radius: 8px;">
                                    <p>Product Image<br/><small>(Image not available)</small></p>
                                </div>
                            </c:when>
                            <c:otherwise>
                                <p style="color: #666;">Product Image<br/><small>(Image not available)</small></p>
                            </c:otherwise>
                        </c:choose>
                    </div>
                    
                    <div class="product-details">
                        <h1>${product.name}</h1>
                        
                        <c:if test="${product.category != null}">
                            <span class="category">${product.category.name}</span>
                        </c:if>
                        
                        <div class="price">₹<fmt:formatNumber value="${product.price}" pattern="#,##0.00"/></div>
                        
                        <div class="stock ${product.stock > 0 ? 'in-stock' : 'out-of-stock'}">
                            <c:choose>
                                <c:when test="${product.stock > 0}">
                                    ✓ In Stock (${product.stock} available)
                                </c:when>
                                <c:otherwise>
                                    ✗ Out of Stock
                                </c:otherwise>
                            </c:choose>
                        </div>
                        
                        <c:if test="${not empty product.description}">
                            <div class="description">
                                <h3>Description</h3>
                                <p>${product.description}</p>
                            </div>
                        </c:if>
                        
                        <c:choose>
                            <c:when test="${empty sessionScope.user}">
                                <div class="add-to-cart">
                                    <p><a href="${pageContext.request.contextPath}/auth/login">Login</a> to add items to cart</p>
                                </div>
                            </c:when>
                            <c:when test="${product.stock > 0}">
                                <div class="add-to-cart">
                                    <form action="${pageContext.request.contextPath}/cart/add" method="post">
                                        <input type="hidden" name="productId" value="${product.id}"/>
                                        <label for="quantity">Quantity:</label>
                                        <input type="number" id="quantity" name="quantity" value="1" min="1" max="${product.stock}"/>
                                        <button type="submit">Add to Cart</button>
                                    </form>
                                </div>
                            </c:when>
                            <c:otherwise>
                                <div class="add-to-cart">
                                    <button disabled>Out of Stock</button>
                                </div>
                            </c:otherwise>
                        </c:choose>
                    </div>
                </div>
                
                <div class="back-link">
                    <a href="${pageContext.request.contextPath}/products">← Back to Products</a>
                </div>
            </div>
        </c:when>
        <c:otherwise>
            <div style="text-align: center; margin: 50px 0;">
                <h2>Product Not Found</h2>
                <p>The product you're looking for doesn't exist.</p>
                <a href="${pageContext.request.contextPath}/products">Browse Products</a>
            </div>
        </c:otherwise>
    </c:choose>
</body>
</html>