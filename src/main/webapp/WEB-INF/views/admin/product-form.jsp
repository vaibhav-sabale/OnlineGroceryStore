<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>${isEdit ? 'Edit' : 'Add'} Product - Admin</title>
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; background-color: #f8f9fa; }
        .header { display: flex; justify-content: space-between; align-items: center; margin-bottom: 30px; background-color: white; padding: 20px; border-radius: 8px; box-shadow: 0 2px 4px rgba(0,0,0,0.1); }
        .admin-nav { background-color: #007bff; padding: 15px; border-radius: 8px; margin-bottom: 30px; }
        .admin-nav a { color: white; text-decoration: none; margin-right: 20px; padding: 8px 16px; border-radius: 4px; }
        .admin-nav a:hover, .admin-nav a.active { background-color: rgba(255,255,255,0.2); }
        .content { background-color: white; padding: 30px; border-radius: 8px; box-shadow: 0 2px 4px rgba(0,0,0,0.1); max-width: 600px; margin: 0 auto; }
        .form-group { margin-bottom: 20px; }
        .form-group label { display: block; margin-bottom: 5px; font-weight: bold; color: #333; }
        .form-group input, .form-group textarea, .form-group select { width: 100%; padding: 10px; border: 1px solid #ddd; border-radius: 4px; font-size: 16px; }
        .form-group textarea { height: 100px; resize: vertical; }
        .form-group small { color: #666; font-size: 14px; }
        .form-actions { display: flex; gap: 15px; margin-top: 30px; }
        .btn { padding: 12px 24px; border: none; border-radius: 4px; text-decoration: none; cursor: pointer; font-size: 16px; }
        .btn-primary { background-color: #007bff; color: white; }
        .btn-primary:hover { background-color: #0056b3; }
        .btn-secondary { background-color: #6c757d; color: white; }
        .btn-secondary:hover { background-color: #5a6268; }
        .alert { padding: 10px; margin: 10px 0; border-radius: 4px; }
        .alert-error { background-color: #f8d7da; color: #721c24; border: 1px solid #f5c6cb; }
        .required { color: #dc3545; }
    </style>
</head>
<body>
    <div class="header">
        <h1>${isEdit ? 'Edit' : 'Add'} Product</h1>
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
        <h2>${isEdit ? 'Edit Product' : 'Add New Product'}</h2>

        <c:if test="${not empty error}">
            <div class="alert alert-error">${error}</div>
        </c:if>

        <form method="post" action="${isEdit ? pageContext.request.contextPath.concat('/admin/products/edit/').concat(product.id) : pageContext.request.contextPath.concat('/admin/products/new')}">
            <div class="form-group">
                <label for="name">Product Name <span class="required">*</span></label>
                <input type="text" id="name" name="name" value="${product.name}" required maxlength="255">
                <small>Enter the product name (required)</small>
            </div>

            <div class="form-group">
                <label for="description">Description</label>
                <textarea id="description" name="description" maxlength="1000">${product.description}</textarea>
                <small>Product description (optional)</small>
            </div>

            <div class="form-group">
                <label for="categoryId">Category <span class="required">*</span></label>
                <select id="categoryId" name="categoryId" required>
                    <option value="">Select a category</option>
                    <c:forEach var="category" items="${categories}">
                        <option value="${category.id}" ${product.category != null && product.category.id == category.id ? 'selected' : ''}>
                            ${category.name}
                        </option>
                    </c:forEach>
                </select>
                <small>Select the product category (required)</small>
            </div>

            <div class="form-group">
                <label for="price">Price (₹) <span class="required">*</span></label>
                <input type="number" id="price" name="price" value="${product.price}" step="0.01" min="0" required>
                <small>Enter price in Indian Rupees (required)</small>
            </div>

            <div class="form-group">
                <label for="stock">Stock Quantity <span class="required">*</span></label>
                <input type="number" id="stock" name="stock" value="${product.stock}" min="0" required>
                <small>Enter available stock quantity (required)</small>
            </div>

            <div class="form-group">
                <label for="imageUrl">Product Image URL</label>
                <input type="url" id="imageUrl" name="imageUrl" value="${product.imageUrl}" placeholder="https://example.com/image.jpg">
                <small>Enter a valid image URL (optional)</small>
            </div>

            <div class="form-actions">
                <button type="submit" class="btn btn-primary">${isEdit ? 'Update Product' : 'Add Product'}</button>
                <a href="${pageContext.request.contextPath}/admin/products" class="btn btn-secondary">Cancel</a>
            </div>
        </form>
    </div>
</body>
</html>