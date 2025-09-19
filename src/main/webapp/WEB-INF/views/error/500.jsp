<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Server Error - Online Grocery Store</title>
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <style>
        body { font-family: Arial, sans-serif; margin: 0; padding: 40px; background-color: #f8f9fa; text-align: center; }
        .error-container { max-width: 600px; margin: 0 auto; background-color: white; padding: 40px; border-radius: 8px; box-shadow: 0 2px 4px rgba(0,0,0,0.1); }
        .error-code { font-size: 72px; font-weight: bold; color: #dc3545; margin-bottom: 20px; }
        .error-title { font-size: 24px; color: #333; margin-bottom: 15px; }
        .error-message { color: #666; margin-bottom: 30px; line-height: 1.6; }
        .error-actions { display: flex; gap: 15px; justify-content: center; flex-wrap: wrap; }
        .btn { padding: 12px 24px; border: none; border-radius: 4px; text-decoration: none; font-size: 16px; cursor: pointer; }
        .btn-primary { background-color: #007bff; color: white; }
        .btn-primary:hover { background-color: #0056b3; }
        .btn-secondary { background-color: #6c757d; color: white; }
        .btn-secondary:hover { background-color: #5a6268; }
        .error-details { background-color: #f8f9fa; padding: 15px; border-radius: 4px; margin: 20px 0; text-align: left; font-size: 14px; color: #666; }
    </style>
</head>
<body>
    <div class="error-container">
        <div class="error-code">500</div>
        <div class="error-title">Internal Server Error</div>
        <div class="error-message">
            <c:choose>
                <c:when test="${not empty error}">
                    ${error}
                </c:when>
                <c:otherwise>
                    Something went wrong on our end. We're working to fix it.
                </c:otherwise>
            </c:choose>
        </div>
        
        <c:if test="${not empty errorCode}">
            <div class="error-details">
                <strong>Error Code:</strong> ${errorCode}<br>
                <c:if test="${not empty requestUrl}">
                    <strong>Request URL:</strong> ${requestUrl}
                </c:if>
            </div>
        </c:if>
        
        <div class="error-actions">
            <a href="${pageContext.request.contextPath}/" class="btn btn-primary">Go Home</a>
            <a href="javascript:history.back()" class="btn btn-secondary">Go Back</a>
            <a href="${pageContext.request.contextPath}/products" class="btn btn-secondary">Browse Products</a>
        </div>
    </div>
</body>
</html>