<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>User Passwords - Admin</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/static/css/premium-style.css">
    <style>
        .container { max-width: 1200px; margin: 0 auto; padding: 20px; }
        .password-table { width: 100%; border-collapse: collapse; margin: 20px 0; }
        .password-table th, .password-table td { 
            border: 1px solid #ddd; 
            padding: 12px; 
            text-align: left; 
        }
        .password-table th { background: #f5f5f5; font-weight: bold; }
        .password-hash { 
            font-family: monospace; 
            font-size: 12px; 
            word-break: break-all; 
            background: #f8f9fa; 
            padding: 5px; 
            border-radius: 3px;
        }
        .copy-btn { 
            background: #007bff; 
            color: white; 
            border: none; 
            padding: 5px 10px; 
            border-radius: 3px; 
            cursor: pointer; 
            font-size: 12px;
        }
        .copy-btn:hover { background: #0056b3; }
    </style>
</head>
<body>
    <!-- Header -->
    <header class="header">
        <div class="container">
            <div class="header-content">
                <a href="${pageContext.request.contextPath}/" class="logo">FreshMart Admin</a>
                
                <nav class="nav-links">
                    <a href="${pageContext.request.contextPath}/admin" class="nav-link">Dashboard</a>
                    <a href="${pageContext.request.contextPath}/admin/products" class="nav-link">Products</a>
                    <a href="${pageContext.request.contextPath}/admin/categories" class="nav-link">Categories</a>
                    <a href="${pageContext.request.contextPath}/admin/orders" class="nav-link">Orders</a>
                    <a href="${pageContext.request.contextPath}/admin/user-passwords" class="nav-link active">Passwords</a>
                </nav>

                <div class="user-info">
                    <span>Admin Panel</span>
                </div>
            </div>
        </div>
    </header>

    <!-- Main Content -->
    <main class="container">
        <h1>🔐 User Encrypted Passwords</h1>
        <p>All passwords are encrypted using BCrypt with salt rounds.</p>

        <table class="password-table">
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Name</th>
                    <th>Email</th>
                    <th>Encrypted Password</th>
                    <th>Action</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="user" items="${users}">
                    <tr>
                        <td>${user.id}</td>
                        <td>${user.name}</td>
                        <td>${user.email}</td>
                        <td>
                            <div class="password-hash" id="password-${user.id}">
                                ${user.password}
                            </div>
                        </td>
                        <td>
                            <button class="copy-btn" onclick="copyPassword('password-${user.id}')">
                                Copy
                            </button>
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>

        <div style="margin-top: 30px; padding: 20px; background: #e8f4fd; border-radius: 8px;">
            <h3>📋 Password Format Information</h3>
            <p><strong>BCrypt Format:</strong> $2a$[rounds]$[salt][hash]</p>
            <ul>
                <li><strong>$2a$</strong> - BCrypt algorithm identifier</li>
                <li><strong>10</strong> - Number of salt rounds (cost factor)</li>
                <li><strong>Next 22 chars</strong> - Base64 encoded salt</li>
                <li><strong>Remaining chars</strong> - Base64 encoded hash</li>
            </ul>
            <p><em>These passwords cannot be decrypted - they can only be verified against plain text passwords.</em></p>
        </div>
    </main>

    <script>
        function copyPassword(elementId) {
            const element = document.getElementById(elementId);
            const text = element.textContent.trim();
            
            navigator.clipboard.writeText(text).then(function() {
                alert('Password hash copied to clipboard!');
            }, function(err) {
                console.error('Could not copy text: ', err);
                // Fallback for older browsers
                const textArea = document.createElement("textarea");
                textArea.value = text;
                document.body.appendChild(textArea);
                textArea.focus();
                textArea.select();
                try {
                    document.execCommand('copy');
                    alert('Password hash copied to clipboard!');
                } catch (err) {
                    alert('Failed to copy password hash');
                }
                document.body.removeChild(textArea);
            });
        }
    </script>
</body>
</html>