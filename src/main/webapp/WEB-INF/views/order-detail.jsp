<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Order Details - FreshMart</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/static/css/premium-style.css">
    <style>
        .container { max-width: 1200px; margin: 0 auto; padding: 20px; }
        .order-header { background: #f8f9fa; padding: 20px; border-radius: 8px; margin-bottom: 20px; }
        .order-info { display: grid; grid-template-columns: repeat(auto-fit, minmax(300px, 1fr)); gap: 20px; margin-bottom: 20px; }
        .info-card { border: 1px solid #ddd; padding: 20px; border-radius: 8px; }
        .info-card h3 { margin-top: 0; color: #333; }
        .info-item { display: flex; justify-content: space-between; margin: 10px 0; padding: 5px 0; border-bottom: 1px solid #eee; }
        .info-item:last-child { border-bottom: none; }
        .order-items { border: 1px solid #ddd; border-radius: 8px; padding: 20px; margin-bottom: 20px; }
        .order-item { display: flex; justify-content: space-between; align-items: center; padding: 15px 0; border-bottom: 1px solid #eee; }
        .order-item:last-child { border-bottom: none; }
        .item-details h4 { margin: 0 0 5px 0; }
        .item-details p { margin: 0; color: #666; font-size: 0.9em; }
        .btn { padding: 10px 20px; background: #007bff; color: white; text-decoration: none; border-radius: 4px; margin: 5px; }
        .btn:hover { background: #0056b3; }
        .btn-secondary { background: #6c757d; }
        .btn-secondary:hover { background: #545b62; }
        .total-section { background: #e8f5e8; padding: 20px; border-radius: 8px; text-align: center; margin-bottom: 20px; }
        .total-amount { font-size: 1.5em; font-weight: bold; color: #28a745; }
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
                    <a href="${pageContext.request.contextPath}/orders" class="nav-link">Orders</a>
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
        <!-- Breadcrumb -->
        <div style="margin-bottom: 20px;">
            <a href="${pageContext.request.contextPath}/">Home</a> › 
            <a href="${pageContext.request.contextPath}/orders">My Orders</a> › 
            Order #${order.id}
        </div>

        <!-- Order Header -->
        <div class="order-header">
            <h1>Order #${order.id}</h1>
            <p>Status: <strong>${order.status}</strong></p>
            <p>Order Date: ${order.orderDate}</p>
        </div>

        <!-- Order Information -->
        <div class="order-info">
            <!-- Order Summary -->
            <div class="info-card">
                <h3>📋 Order Summary</h3>
                <div class="info-item">
                    <span>Order ID:</span>
                    <span>#${order.id}</span>
                </div>
                <div class="info-item">
                    <span>Status:</span>
                    <span>${order.status}</span>
                </div>
                <div class="info-item">
                    <span>Items:</span>
                    <span>${order.items.size()} products</span>
                </div>
                <div class="info-item">
                    <span>Total:</span>
                    <span>₹${order.totalAmount}</span>
                </div>
            </div>

            <!-- Delivery Information -->
            <div class="info-card">
                <h3>🚚 Delivery Details</h3>
                <c:choose>
                    <c:when test="${not empty order.deliverySlot}">
                        <div class="info-item">
                            <span>Delivery Date:</span>
                            <span>${order.deliverySlot.deliveryDate}</span>
                        </div>
                        <div class="info-item">
                            <span>Time Slot:</span>
                            <span>${order.deliverySlot.formattedTimeRange}</span>
                        </div>
                    </c:when>
                    <c:otherwise>
                        <div class="info-item">
                            <span>Delivery:</span>
                            <span>Not scheduled</span>
                        </div>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>

        <!-- Order Items -->
        <div class="order-items">
            <h3>🛒 Order Items (${order.items.size()})</h3>
            
            <c:forEach var="item" items="${order.items}">
                <div class="order-item">
                    <div class="item-details">
                        <h4>${item.product.name}</h4>
                        <p>Price: ₹${item.price} × Quantity: ${item.quantity}</p>
                    </div>
                    <div class="item-total">
                        <strong>₹${item.price * item.quantity}</strong>
                    </div>
                </div>
            </c:forEach>
        </div>

        <!-- Order Total -->
        <div class="total-section">
            <h3>Order Total</h3>
            <div class="total-amount">₹${order.totalAmount}</div>
        </div>

        <!-- Action Buttons -->
        <div style="text-align: center;">
            <a href="${pageContext.request.contextPath}/orders" class="btn">← Back to Orders</a>
            <a href="${pageContext.request.contextPath}/products" class="btn btn-secondary">Continue Shopping</a>
        </div>
    </main>
</body>
</html>