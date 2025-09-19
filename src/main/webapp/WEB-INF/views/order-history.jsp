<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>My Orders - FreshMart</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/static/css/premium-style.css">
    <style>
        .container { max-width: 1200px; margin: 0 auto; padding: 20px; }
        .order-card { border: 1px solid #ddd; margin: 20px 0; padding: 20px; border-radius: 8px; }
        .order-header { display: flex; justify-content: space-between; margin-bottom: 15px; }
        .order-id { font-size: 1.2em; font-weight: bold; }
        .order-status { padding: 5px 10px; background: #007bff; color: white; border-radius: 4px; }
        .order-info { margin: 10px 0; }
        .no-orders { text-align: center; padding: 50px; }
        .btn { padding: 10px 20px; background: #007bff; color: white; text-decoration: none; border-radius: 4px; }
        .btn:hover { background: #0056b3; }
    </style>
</head>
<body>
    <!-- Header -->
    <header class="header">
        <div class="container">
            <div class="header-content">
                <a href="${pageContext.request.contextPath}/" class="logo">FreshMart</a>
                
                <nav class="nav-links">
                    <a href="${pageContext.request.contextPath}/" class="nav-link">Home</a>
                    <a href="${pageContext.request.contextPath}/products" class="nav-link">Products</a>
                    <a href="${pageContext.request.contextPath}/cart" class="nav-link">Cart</a>
                    <a href="${pageContext.request.contextPath}/orders" class="nav-link active">Orders</a>
                </nav>

                <div class="user-info">
                    <c:if test="${not empty sessionScope.user}">
                        <div class="user-avatar">${sessionScope.user.name.substring(0,1).toUpperCase()}</div>
                        <span>Hi, ${sessionScope.user.name}!</span>
                    </c:if>
                </div>
            </div>
        </div>
    </header>

    <!-- Main Content -->
    <main class="container">
        <h1>📦 My Orders</h1>
        
        <c:if test="${not empty error}">
            <div style="color: red; padding: 10px; background: #ffe6e6; border-radius: 4px; margin: 20px 0;">
                Error: ${error}
            </div>
        </c:if>
        
        <p>Total orders: <c:out value="${orders.size()}" default="0"/></p>
        
        <c:choose>
            <c:when test="${not empty orders}">
                <div class="orders-list">
                    <c:forEach var="order" items="${orders}">
                        <div class="order-card">
                            <div class="order-header">
                                <div class="order-id">Order #${order.id}</div>
                                <div class="order-status">${order.status}</div>
                            </div>
                            <div class="order-info">
                                <p><strong>Date:</strong> ${order.orderDate}</p>
                                <p><strong>Total:</strong> ₹${order.totalAmount}</p>
                                <p><strong>Items:</strong> ${order.items.size()} items</p>
                                <c:if test="${not empty order.deliverySlot}">
                                    <p><strong>Delivery:</strong> ${order.deliverySlot.deliveryDate}</p>
                                </c:if>
                            </div>
                            <a href="${pageContext.request.contextPath}/orders/${order.id}" class="btn">View Details</a>
                        </div>
                    </c:forEach>
                </div>
            </c:when>
            <c:otherwise>
                <div class="no-orders">
                    <h3>No orders found</h3>
                    <p>You haven't placed any orders yet.</p>
                    <a href="${pageContext.request.contextPath}/products" class="btn">Start Shopping</a>
                </div>
            </c:otherwise>
        </c:choose>
    </main>
</body>
</html>