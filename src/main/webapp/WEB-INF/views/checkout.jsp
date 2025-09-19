<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Checkout - FreshMart</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/static/css/premium-style.css">
    <style>
        .checkout-container {
            display: grid;
            grid-template-columns: 1fr 400px;
            gap: 2rem;
            margin-top: 2rem;
        }
        
        .delivery-slots {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(280px, 1fr));
            gap: 1rem;
            margin: 1.5rem 0;
        }
        
        .delivery-slot {
            border: 2px solid var(--border-color);
            border-radius: var(--radius-lg);
            padding: 1.5rem;
            cursor: pointer;
            transition: all 0.3s ease;
            background: var(--bg-primary);
            position: relative;
        }
        
        .delivery-slot:hover {
            border-color: var(--primary-color);
            box-shadow: var(--shadow-md);
            transform: translateY(-2px);
        }
        
        .delivery-slot.selected {
            border-color: var(--primary-color);
            background: rgb(99 102 241 / 0.05);
            box-shadow: var(--shadow-lg);
        }
        
        .delivery-slot.unavailable {
            opacity: 0.5;
            cursor: not-allowed;
            background: var(--bg-tertiary);
        }
        
        .delivery-slot input[type="radio"] {
            position: absolute;
            opacity: 0;
            pointer-events: none;
        }
        
        .slot-header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 1rem;
        }
        
        .slot-date {
            font-weight: 600;
            color: var(--text-primary);
            font-size: 1.125rem;
        }
        
        .slot-time {
            background: var(--primary-color);
            color: white;
            padding: 0.5rem 1rem;
            border-radius: var(--radius-md);
            font-weight: 500;
            font-size: 0.875rem;
        }
        
        .order-summary {
            background: var(--bg-primary);
            border-radius: var(--radius-xl);
            padding: 2rem;
            box-shadow: var(--shadow-lg);
            border: 1px solid var(--border-light);
            height: fit-content;
            position: sticky;
            top: 2rem;
        }
        
        .order-item {
            display: flex;
            justify-content: space-between;
            align-items: center;
            padding: 1rem 0;
            border-bottom: 1px solid var(--border-light);
        }
        
        .order-item:last-child {
            border-bottom: none;
        }
        
        .item-details h5 {
            margin: 0 0 0.25rem 0;
            font-weight: 600;
        }
        
        .item-details p {
            margin: 0;
            color: var(--text-secondary);
            font-size: 0.875rem;
        }
        
        .item-price {
            font-weight: 600;
            color: var(--primary-color);
        }
        
        .total-section {
            margin-top: 1.5rem;
            padding-top: 1.5rem;
            border-top: 2px solid var(--primary-color);
        }
        
        .total-row {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 0.5rem;
        }
        
        .total-final {
            font-size: 1.5rem;
            font-weight: 700;
            color: var(--primary-color);
        }
        
        .spinner {
            display: inline-block;
            width: 16px;
            height: 16px;
            border: 2px solid rgba(255, 255, 255, 0.3);
            border-radius: 50%;
            border-top-color: white;
            animation: spin 1s ease-in-out infinite;
            margin-right: 8px;
        }
        
        @keyframes spin {
            to { transform: rotate(360deg); }
        }
        
        @media (max-width: 768px) {
            .checkout-container {
                grid-template-columns: 1fr;
                gap: 1.5rem;
            }
            
            .delivery-slots {
                grid-template-columns: 1fr;
            }
            
            .order-summary {
                position: static;
            }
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
                    <a href="${pageContext.request.contextPath}/" class="nav-link">Home</a>
                    <a href="${pageContext.request.contextPath}/products" class="nav-link">Products</a>
                    <a href="${pageContext.request.contextPath}/cart" class="nav-link">Cart</a>
                    <a href="${pageContext.request.contextPath}/orders" class="nav-link">Orders</a>
                </nav>

                <div class="user-info">
                    <div class="user-avatar">${sessionScope.user.name.substring(0,1).toUpperCase()}</div>
                    <span>Hi, ${sessionScope.user.name}!</span>
                </div>
            </div>
        </div>
    </header>

    <!-- Main Content -->
    <main class="container">
        <!-- Alerts -->
        <c:if test="${not empty error}">
            <div class="alert alert-error">
                <span>⚠️</span> ${error}
            </div>
        </c:if>

        <form action="${pageContext.request.contextPath}/checkout/confirm" method="post" id="checkoutForm">
            <div class="checkout-container">
                <!-- Main Checkout Content -->
                <div>
                    <div class="card">
                        <div class="card-header">
                            <h2>📅 Choose Your Delivery Slot</h2>
                            <p style="color: var(--text-secondary); margin: 0;">Select a convenient time for your fresh groceries delivery</p>
                        </div>
                        
                        <div class="card-body">
                            <c:choose>
                                <c:when test="${not empty deliverySlots}">
                                    <div class="delivery-slots">
                                        <c:forEach var="slot" items="${deliverySlots}">
                                            <div class="delivery-slot ${slot.available ? '' : 'unavailable'}" onclick="selectSlot(this, ${slot.id})">
                                                <input type="radio" name="deliverySlotId" value="${slot.id}" 
                                                       ${slot.available ? '' : 'disabled'} required>
                                                
                                                <div class="slot-header">
                                                    <div class="slot-date">
                                                        ${slot.deliveryDate} - ${slot.deliveryDate.dayOfWeek.name().substring(0,3)}
                                                    </div>
                                                    <div class="slot-time">${slot.formattedTimeRange}</div>
                                                </div>
                                                
                                                <div class="slot-availability">
                                                    <c:choose>
                                                        <c:when test="${slot.availableSlots > 5}">
                                                            <span class="slot-available">✅ ${slot.availableSlots} slots available</span>
                                                        </c:when>
                                                        <c:when test="${slot.availableSlots > 0}">
                                                            <span class="slot-limited">⚠️ Only ${slot.availableSlots} slots left</span>
                                                        </c:when>
                                                        <c:otherwise>
                                                            <span class="slot-full">❌ Fully booked</span>
                                                        </c:otherwise>
                                                    </c:choose>
                                                </div>
                                            </div>
                                        </c:forEach>
                                    </div>
                                </c:when>
                                <c:otherwise>
                                    <div class="text-center p-6">
                                        <div style="font-size: 4rem; margin-bottom: 1rem;">📅</div>
                                        <h3>No delivery slots available</h3>
                                        <p style="color: var(--text-secondary);">Please try again later or contact support</p>
                                        <a href="${pageContext.request.contextPath}/cart" class="btn btn-secondary mt-4">Back to Cart</a>
                                    </div>
                                </c:otherwise>
                            </c:choose>
                        </div>
                    </div>

                    <!-- Delivery Address -->
                    <div class="card mt-4">
                        <div class="card-header">
                            <h3>📍 Delivery Address</h3>
                        </div>
                        <div class="card-body">
                            <div class="delivery-info">
                                <h4>${sessionScope.user.name}</h4>
                                <p>${sessionScope.user.address}</p>
                            </div>
                        </div>
                    </div>

                    <!-- Action Buttons -->
                    <div class="flex gap-4 mt-6">
                        <a href="${pageContext.request.contextPath}/cart" class="btn btn-secondary btn-lg">
                            ← Back to Cart
                        </a>
                        <c:if test="${not empty deliverySlots}">
                            <button type="submit" class="btn btn-primary btn-lg flex-1" id="confirmBtn" disabled>
                                Confirm Order →
                            </button>
                        </c:if>
                    </div>
                </div>

                <!-- Order Summary Sidebar -->
                <div class="order-summary">
                    <h3 style="margin-bottom: 1.5rem;">📋 Order Summary</h3>
                    
                    <c:forEach var="item" items="${cart.items}">
                        <div class="order-item">
                            <div class="item-details">
                                <h5>${item.product.name}</h5>
                                <p>Qty: ${item.quantity} × ₹<fmt:formatNumber value="${item.price}" pattern="#,##0.00"/></p>
                            </div>
                            <div class="item-price">₹<fmt:formatNumber value="${item.price * item.quantity}" pattern="#,##0.00"/></div>
                        </div>
                    </c:forEach>
                    
                    <div class="total-section">
                        <div class="total-row">
                            <span>Subtotal:</span>
                            <span>₹<fmt:formatNumber value="${cart.total}" pattern="#,##0.00"/></span>
                        </div>
                        <div class="total-row">
                            <span>Delivery:</span>
                            <span style="color: var(--success-color);">FREE</span>
                        </div>
                        <div class="total-row total-final">
                            <span>Total:</span>
                            <span>₹<fmt:formatNumber value="${cart.total}" pattern="#,##0.00"/></span>
                        </div>
                    </div>
                    
                    <div style="margin-top: 1.5rem; padding: 1rem; background: var(--bg-secondary); border-radius: var(--radius-md);">
                        <p style="margin: 0; font-size: 0.875rem; color: var(--text-secondary);">
                            🚚 <strong>Free delivery</strong> on orders above ₹500<br>
                            💰 <strong>Cash on delivery</strong> available<br>
                            🔄 <strong>Easy returns</strong> within 24 hours
                        </p>
                    </div>
                </div>
            </div>
        </form>
    </main>

    <script>
        function selectSlot(element, slotId) {
            if (element.classList.contains('unavailable')) {
                return;
            }
            
            // Remove selection from all slots
            document.querySelectorAll('.delivery-slot').forEach(slot => {
                slot.classList.remove('selected');
            });
            
            // Add selection to clicked slot
            element.classList.add('selected');
            
            // Check the radio button
            element.querySelector('input[type="radio"]').checked = true;
            
            // Enable confirm button
            document.getElementById('confirmBtn').disabled = false;
            document.getElementById('confirmBtn').style.opacity = '1';
        }

        // Add loading state to confirm button
        document.addEventListener('DOMContentLoaded', function() {
            const form = document.getElementById('checkoutForm');
            const confirmBtn = document.getElementById('confirmBtn');
            
            if (form && confirmBtn) {
                form.addEventListener('submit', function(e) {
                    // Check if a delivery slot is selected
                    const selectedSlot = document.querySelector('input[name="deliverySlotId"]:checked');
                    if (!selectedSlot) {
                        e.preventDefault();
                        alert('Please select a delivery slot before confirming your order.');
                        return false;
                    }
                    
                    console.log('Order confirmation started with delivery slot:', selectedSlot.value);
                    
                    confirmBtn.innerHTML = '<span class="spinner"></span> Processing Order...';
                    confirmBtn.disabled = true;
                });
            }
        });
    </script>
</body>
</html>