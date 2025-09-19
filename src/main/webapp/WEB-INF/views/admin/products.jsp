<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
    <title>Manage Products - Admin</title>
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; background-color: #f8f9fa; }
        .header { display: flex; justify-content: space-between; align-items: center; margin-bottom: 30px; background-color: white; padding: 20px; border-radius: 8px; box-shadow: 0 2px 4px rgba(0,0,0,0.1); }
        .admin-nav { background-color: #007bff; padding: 15px; border-radius: 8px; margin-bottom: 30px; }
        .admin-nav a { color: white; text-decoration: none; margin-right: 20px; padding: 8px 16px; border-radius: 4px; }
        .admin-nav a:hover, .admin-nav a.active { background-color: rgba(255,255,255,0.2); }
        .content { background-color: white; padding: 20px; border-radius: 8px; box-shadow: 0 2px 4px rgba(0,0,0,0.1); }
        .content-header { display: flex; justify-content: space-between; align-items: center; margin-bottom: 20px; }
        .btn { padding: 8px 16px; border: none; border-radius: 4px; text-decoration: none; cursor: pointer; font-size: 14px; }
        .btn-primary { background-color: #007bff; color: white; }
        .btn-primary:hover { background-color: #0056b3; }
        .btn-success { background-color: #28a745; color: white; }
        .btn-success:hover { background-color: #218838; }
        .btn-danger { background-color: #dc3545; color: white; }
        .btn-danger:hover { background-color: #c82333; }
        .btn-warning { background-color: #ffc107; color: #212529; }
        .btn-warning:hover { background-color: #e0a800; }
        .products-table { width: 100%; border-collapse: collapse; margin-top: 20px; }
        .products-table th, .products-table td { padding: 12px; text-align: left; border-bottom: 1px solid #ddd; }
        .products-table th { background-color: #f8f9fa; font-weight: bold; }
        .products-table tr:hover { background-color: #f8f9fa; }
        .stock-low { color: #dc3545; font-weight: bold; }
        .stock-ok { color: #28a745; }
        .actions { display: flex; gap: 5px; }
        .alert { padding: 10px; margin: 10px 0; border-radius: 4px; }
        .alert-success { background-color: #d4edda; color: #155724; border: 1px solid #c3e6cb; }
        .alert-error { background-color: #f8d7da; color: #721c24; border: 1px solid #f5c6cb; }
    </style>
</head>
<body>
    <div class="header">
        <h1>Manage Products</h1>
        <div>
            Welcome, ${sessionScope.user.name}! | 
            <a href="${pageContext.request.contextPath}/">Store Front</a> |
            <a href="${pageContext.request.contextPath}/auth/logout">Logout</a>
        </div>
    </div>

    <div class="admin-nav">
        <a href="${pageContext.request.contextPath}/admin/dashboard">Dashboard</a>
        <a href="${pageContext.request.contextPath}/admin/products" class="active">Products</a>
        <a href="${pageContext.request.contextPath}/admin/categories">Categories</a>
        <a href="${pageContext.request.contextPath}/admin/orders">Orders</a>
    </div>

    <div class="content">
        <div class="content-header">
            <h2>Products Management</h2>
            <a href="${pageContext.request.contextPath}/admin/products/new" class="btn btn-success">Add New Product</a>
        </div>

        <c:if test="${not empty success}">
            <div class="alert alert-success">${success}</div>
        </c:if>
        
        <c:if test="${not empty error}">
            <div class="alert alert-error">${error}</div>
        </c:if>

        <c:choose>
            <c:when test="${not empty products}">
                <table class="products-table">
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Name</th>
                            <th>Category</th>
                            <th>Price</th>
                            <th>Stock</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="product" items="${products}">
                            <tr>
                                <td>${product.id}</td>
                                <td>
                                    <strong>${product.name}</strong>
                                    <c:if test="${not empty product.description}">
                                        <br><small style="color: #666;">${product.description}</small>
                                    </c:if>
                                </td>
                                <td>
                                    <c:choose>
                                        <c:when test="${product.category != null}">
                                            ${product.category.name}
                                        </c:when>
                                        <c:otherwise>
                                            <em>No category</em>
                                        </c:otherwise>
                                    </c:choose>
                                </td>
                                <td>₹<fmt:formatNumber value="${product.price}" pattern="#,##0.00"/></td>
                                <td>
                                    <span class="${product.stock < 10 ? 'stock-low' : 'stock-ok'}">
                                        ${product.stock}
                                        <c:if test="${product.stock < 10}"> (Low)</c:if>
                                    </span>
                                </td>
                                <td>
                                    <div class="actions">
                                        <a href="${pageContext.request.contextPath}/admin/products/edit/${product.id}" class="btn btn-warning">Edit</a>
                                        <form method="post" action="${pageContext.request.contextPath}/admin/products/delete/${product.id}" style="display: inline;">
                                            <button type="submit" class="btn btn-danger" onclick="return confirm('Are you sure you want to delete this product?')">Delete</button>
                                        </form>
                                    </div>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </c:when>
            <c:otherwise>
                <div style="text-align: center; margin: 50px 0; color: #666;">
                    <h3>No products found</h3>
                    <p>Start by adding your first product.</p>
                    <a href="${pageContext.request.contextPath}/admin/products/new" class="btn btn-success">Add Product</a>
                </div>
            </c:otherwise>
        </c:choose>
    </div>
</body>
</html>