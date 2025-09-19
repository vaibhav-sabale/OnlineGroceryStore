<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Admin Dashboard - Online Grocery Store</title>
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; background-color: #f8f9fa; }
        .header { display: flex; justify-content: space-between; align-items: center; margin-bottom: 30px; background-color: white; padding: 20px; border-radius: 8px; box-shadow: 0 2px 4px rgba(0,0,0,0.1); }
        .admin-nav { background-color: #007bff; padding: 15px; border-radius: 8px; margin-bottom: 30px; }
        .admin-nav a { color: white; text-decoration: none; margin-right: 20px; padding: 8px 16px; border-radius: 4px; }
        .admin-nav a:hover, .admin-nav a.active { background-color: rgba(255,255,255,0.2); }
        .dashboard-stats { display: grid; grid-template-columns: repeat(auto-fit, minmax(250px, 1fr)); gap: 20px; margin-bottom: 30px; }
        .stat-card { background-color: white; padding: 20px; border-radius: 8px; box-shadow: 0 2px 4px rgba(0,0,0,0.1); text-align: center; }
        .stat-card h3 { margin: 0 0 10px 0; color: #333; }
        .stat-card .stat-number { font-size: 36px; font-weight: bold; color: #007bff; margin: 10px 0; }
        .stat-card .stat-label { color: #666; font-size: 14px; }
        .quick-actions { background-color: white; padding: 20px; border-radius: 8px; box-shadow: 0 2px 4px rgba(0,0,0,0.1); }
        .quick-actions h3 { margin: 0 0 20px 0; color: #333; }
        .action-buttons { display: grid; grid-template-columns: repeat(auto-fit, minmax(200px, 1fr)); gap: 15px; }
        .action-btn { display: block; text-align: center; padding: 15px; background-color: #007bff; color: white; text-decoration: none; border-radius: 4px; transition: background-color 0.3s; }
        .action-btn:hover { background-color: #0056b3; }
        .action-btn.secondary { background-color: #6c757d; }
        .action-btn.secondary:hover { background-color: #5a6268; }
        .action-btn.success { background-color: #28a745; }
        .action-btn.success:hover { background-color: #218838; }
    </style>
</head>
<body>
    <div class="header">
        <h1>Admin Dashboard</h1>
        <div>
            Welcome, ${sessionScope.user.name}! | 
            <a href="${pageContext.request.contextPath}/">Store Front</a> |
            <a href="${pageContext.request.contextPath}/auth/logout">Logout</a>
        </div>
    </div>

    <div class="admin-nav">
        <a href="${pageContext.request.contextPath}/admin/dashboard" class="active">Dashboard</a>
        <a href="${pageContext.request.contextPath}/admin/products">Products</a>
        <a href="${pageContext.request.contextPath}/admin/categories">Categories</a>
        <a href="${pageContext.request.contextPath}/admin/orders">Orders</a>
        <a href="${pageContext.request.contextPath}/admin/user-passwords">🔐 Passwords</a>
    </div>

    <div class="dashboard-stats">
        <div class="stat-card">
            <h3>Total Products</h3>
            <div class="stat-number">${totalProducts}</div>
            <div class="stat-label">Products in catalog</div>
        </div>
        
        <div class="stat-card">
            <h3>Categories</h3>
            <div class="stat-number">${totalCategories}</div>
            <div class="stat-label">Product categories</div>
        </div>
        
        <div class="stat-card">
            <h3>Low Stock Alert</h3>
            <div class="stat-number" style="color: #dc3545;">${lowStockProducts}</div>
            <div class="stat-label">Products with stock < 10</div>
        </div>
    </div>

    <div class="quick-actions">
        <h3>Quick Actions</h3>
        <div class="action-buttons">
            <a href="${pageContext.request.contextPath}/admin/products/new" class="action-btn success">Add New Product</a>
            <a href="${pageContext.request.contextPath}/admin/products" class="action-btn">Manage Products</a>
            <a href="${pageContext.request.contextPath}/admin/categories" class="action-btn secondary">Manage Categories</a>
            <a href="${pageContext.request.contextPath}/admin/orders" class="action-btn">View Orders</a>
            <a href="${pageContext.request.contextPath}/admin/user-passwords" class="action-btn" style="background-color: #dc3545;">🔐 View User Passwords</a>
        </div>
    </div>
</body>
</html>