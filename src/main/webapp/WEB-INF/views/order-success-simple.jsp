<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Order Success</title>
</head>
<body>
    <h1>🎉 Order Confirmed!</h1>
    <p>${successMessage}</p>
    <p>Order ID: ${orderId}</p>
    <p>Total: ₹${orderTotal}</p>
    <a href="${pageContext.request.contextPath}/orders">View Orders</a>
    <br><br>
    <a href="${pageContext.request.contextPath}/products">Continue Shopping</a>
</body>
</html>