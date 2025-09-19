<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
    <title>Shopping Cart - Online Grocery Store</title>
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; }
        .header { display: flex; justify-content: space-between; align-items: center; margin-bottom: 20px; }
        .user-info { background-color: #f8f9fa; padding: 10px; border-radius: 4px; }
        .nav-links { margin-bottom: 20px; }
        .nav-links a { margin-right: 15px; text-decoration: none; color: #007bff; }
        .nav-links a:hover { text-decoration: underline; }
        .cart-container { max-width: 1000px; margin: 0 auto; }
        .cart-item { display: grid; grid-template-columns: 1fr 100px 120px 100px 80px; gap: 15px; align-items: center; padding: 15px; border-bottom: 1px solid #eee; }
        .cart-item:last-child { border-bottom: none; }
        .cart-item .product-info h4 { margin: 0 0 5px 0; }
        .cart-item .product-info p { margin: 0; color: #666; font-size: 14px; }
        .cart-item .price { font-weight: bold; color: #007bff; }
        .cart-item .quantity input { width: 60px; padding: 5px; text-align: center; border: 1px solid #ddd; border-radius: 4px; }
        .cart-item .subtotal { font-weight: bold; }
        .cart-item .actions button { background-color: #dc3545; color: white; border: none; padding: 5px 10px; border-radius: 4px; cursor: pointer; font-size: 12px; }
        .cart-item .actions button:hover { background-color: #c82333; }
        .cart-header { display: grid; grid-template-columns: 1fr 100px 120px 100px 80px; gap: 15px; padding: 10px 15px; background-color: #f8f9fa; font-weight: bold; border-radius: 4px; margin-bottom: 10px; }
        .cart-summary { background-color: #f8f9fa; padding: 20px; border-radius: 8px; margin-top: 20px; }
        .cart-summary .total { font-size: 20px; font-weight: bold; color: #007bff; margin: 10px 0; }
        .cart-actions { display: flex; gap: 15px; margin-top: 20px; }
        .cart-actions button, .cart-actions a { padding: 12px 24px; border: none; border-radius: 4px; text-decoration: none; font-size: 16px; cursor: pointer; }
        .btn-primary { background-color: #007bff; color: white; }
        .btn-primary:hover { background-color: #0056b3; }
        .btn-success { background-color: #28a745; color: white; }
        .btn-success:hover { background-color: #218838; }
        .btn-danger { background-color: #dc3545; color: white; }
        .btn-danger:hover { background-color: #c82333; }
        .btn-secondary { background-color: #6c757d; color: white; }
        .btn-secondary:hover { background-color: #5a6268; }
        .empty-cart { text-align: center; margin: 50px 0; color: #666; }
        .alert { padding: 10px; margin: 10px 0; border-radius: 4px; }
        .alert-success { background-color: #d4edda; color: #155724; border: 1px solid #c3e6cb; }
        .alert-error { background-color: #f8d7da; color: #721c24; border: 1px solid #f5c6cb; }
    </style>
</head>
<body>
    <div class="header">
        <h1>Online Grocery Store - Shopping Cart</h1>
        <div class="user-info">
            Welcome, ${sessionScope.user.name}! | 
            <a href="${pageContext.request.contextPath}/products">Continue Shopping</a> |
            <a href="${pageContext.request.contextPath}/auth/logout">Logout</a>
        </div>
    </div>

    <div class="nav-links">
        <a href="${pageContext.request.contextPath}/">Home</a>
        <a href="${pageContext.request.contextPath}/products">Products</a>
        <a href="${pageContext.request.contextPath}/orders">My Orders</a>
    </div>

    <c:if test="${not empty success}">
        <div class="alert alert-success">${success}</div>
    </c:if>
    
    <c:if test="${not empty error}">
        <div class="alert alert-error">${error}</div>
    </c:if>

    <div class="cart-container">
        <c:choose>
            <c:when test="${cart != null && not empty cart.items}">
                <div class="cart-header">
                    <div>Product</div>
                    <div>Price</div>
                    <div>Quantity</div>
                    <div>Subtotal</div>
                    <div>Action</div>
                </div>

                <c:forEach var="item" items="${cart.items}">
                    <div class="cart-item">
                        <div class="product-info">
                            <h4>${item.product.name}</h4>
                            <p>${item.product.description}</p>
                            <c:if test="${item.product.category != null}">
                                <small style="background-color: #e9ecef; padding: 2px 6px; border-radius: 8px;">${item.product.category.name}</small>
                            </c:if>
                        </div>
                        
                        <div class="price">₹<fmt:formatNumber value="${item.price}" pattern="#,##0.00"/></div>
                        
                        <div class="quantity">
                            <form method="post" action="${pageContext.request.contextPath}/cart/update" style="display: inline;">
                                <input type="hidden" name="cartItemId" value="${item.id}"/>
                                <input type="number" name="quantity" value="${item.quantity}" min="1" max="${item.product.stock}" onchange="this.form.submit()"/>
                            </form>
                        </div>
                        
                        <div class="subtotal">₹<fmt:formatNumber value="${item.price * item.quantity}" pattern="#,##0.00"/></div>
                        
                        <div class="actions">
                            <form method="post" action="${pageContext.request.contextPath}/cart/remove/${item.id}" style="display: inline;">
                                <button type="submit" onclick="return confirm('Remove this item from cart?')">Remove</button>
                            </form>
                        </div>
                    </div>
                </c:forEach>

                <div class="cart-summary">
                    <div class="total">
                        Total: ₹<fmt:formatNumber value="${cart.total}" pattern="#,##0.00"/>
                    </div>
                    
                    <div class="cart-actions">
                        <a href="${pageContext.request.contextPath}/products" class="btn-secondary">Continue Shopping</a>
                        <a href="${pageContext.request.contextPath}/checkout" class="btn-success">Proceed to Checkout</a>
                        <form method="post" action="${pageContext.request.contextPath}/cart/clear" style="display: inline;">
                            <button type="submit" class="btn-danger" onclick="return confirm('Clear entire cart?')">Clear Cart</button>
                        </form>
                    </div>
                </div>
            </c:when>
            <c:otherwise>
                <div class="empty-cart">
                    <h2>Your cart is empty</h2>
                    <p>Add some products to your cart to get started!</p>
                    <a href="${pageContext.request.contextPath}/products" class="btn-primary">Start Shopping</a>
                </div>
            </c:otherwise>
        </c:choose>
    </div>
</body>
</html>