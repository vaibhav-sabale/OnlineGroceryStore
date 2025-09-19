<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Manage Categories - Admin</title>
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; background-color: #f8f9fa; }
        .header { display: flex; justify-content: space-between; align-items: center; margin-bottom: 30px; background-color: white; padding: 20px; border-radius: 8px; box-shadow: 0 2px 4px rgba(0,0,0,0.1); }
        .admin-nav { background-color: #007bff; padding: 15px; border-radius: 8px; margin-bottom: 30px; }
        .admin-nav a { color: white; text-decoration: none; margin-right: 20px; padding: 8px 16px; border-radius: 4px; }
        .admin-nav a:hover, .admin-nav a.active { background-color: rgba(255,255,255,0.2); }
        .content { background-color: white; padding: 20px; border-radius: 8px; box-shadow: 0 2px 4px rgba(0,0,0,0.1); }
        .content-grid { display: grid; grid-template-columns: 1fr 2fr; gap: 30px; }
        .add-category { background-color: #f8f9fa; padding: 20px; border-radius: 8px; }
        .add-category h3 { margin: 0 0 20px 0; color: #333; }
        .form-group { margin-bottom: 15px; }
        .form-group label { display: block; margin-bottom: 5px; font-weight: bold; color: #333; }
        .form-group input { width: 100%; padding: 10px; border: 1px solid #ddd; border-radius: 4px; }
        .btn { padding: 10px 20px; border: none; border-radius: 4px; cursor: pointer; font-size: 14px; }
        .btn-success { background-color: #28a745; color: white; }
        .btn-success:hover { background-color: #218838; }
        .btn-danger { background-color: #dc3545; color: white; }
        .btn-danger:hover { background-color: #c82333; }
        .categories-list h3 { margin: 0 0 20px 0; color: #333; }
        .category-item { display: flex; justify-content: space-between; align-items: center; padding: 15px; border: 1px solid #ddd; border-radius: 4px; margin-bottom: 10px; }
        .category-item:hover { background-color: #f8f9fa; }
        .category-name { font-weight: bold; color: #333; }
        .alert { padding: 10px; margin: 10px 0; border-radius: 4px; }
        .alert-success { background-color: #d4edda; color: #155724; border: 1px solid #c3e6cb; }
        .alert-error { background-color: #f8d7da; color: #721c24; border: 1px solid #f5c6cb; }
        .required { color: #dc3545; }
    </style>
</head>
<body>
    <div class="header">
        <h1>Manage Categories</h1>
        <div>
            Welcome, ${sessionScope.user.name}! | 
            <a href="${pageContext.request.contextPath}/">Store Front</a> |
            <a href="${pageContext.request.contextPath}/auth/logout">Logout</a>
        </div>
    </div>

    <div class="admin-nav">
        <a href="${pageContext.request.contextPath}/admin/dashboard">Dashboard</a>
        <a href="${pageContext.request.contextPath}/admin/products">Products</a>
        <a href="${pageContext.request.contextPath}/admin/categories" class="active">Categories</a>
        <a href="${pageContext.request.contextPath}/admin/orders">Orders</a>
    </div>

    <div class="content">
        <c:if test="${not empty success}">
            <div class="alert alert-success">${success}</div>
        </c:if>
        
        <c:if test="${not empty error}">
            <div class="alert alert-error">${error}</div>
        </c:if>

        <div class="content-grid">
            <div class="add-category">
                <h3>Add New Category</h3>
                <form method="post" action="${pageContext.request.contextPath}/admin/categories/new">
                    <div class="form-group">
                        <label for="name">Category Name <span class="required">*</span></label>
                        <input type="text" id="name" name="name" value="${newCategory.name}" required maxlength="100">
                    </div>
                    <button type="submit" class="btn btn-success">Add Category</button>
                </form>
            </div>

            <div class="categories-list">
                <h3>Existing Categories</h3>
                <c:choose>
                    <c:when test="${not empty categories}">
                        <c:forEach var="category" items="${categories}">
                            <div class="category-item">
                                <div class="category-name">${category.name}</div>
                                <form method="post" action="${pageContext.request.contextPath}/admin/categories/delete/${category.id}" style="display: inline;">
                                    <button type="submit" class="btn btn-danger" onclick="return confirm('Are you sure you want to delete this category? This action cannot be undone.')">Delete</button>
                                </form>
                            </div>
                        </c:forEach>
                    </c:when>
                    <c:otherwise>
                        <div style="text-align: center; color: #666; padding: 40px;">
                            <p>No categories found. Add your first category to get started.</p>
                        </div>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>
    </div>
</body>
</html>