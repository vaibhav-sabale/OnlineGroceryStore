<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Register - Online Grocery Store</title>
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; }
        .form-container { max-width: 400px; margin: 0 auto; }
        .form-group { margin-bottom: 15px; }
        label { display: block; margin-bottom: 5px; font-weight: bold; }
        input[type="text"], input[type="email"], input[type="password"], textarea {
            width: 100%; padding: 8px; border: 1px solid #ddd; border-radius: 4px;
        }
        button { background-color: #007bff; color: white; padding: 10px 20px; border: none; border-radius: 4px; cursor: pointer; }
        button:hover { background-color: #0056b3; }
        .error { color: red; margin-top: 10px; }
        .success { color: green; margin-top: 10px; }
        .nav-links { text-align: center; margin-top: 20px; }
        .nav-links a { margin: 0 10px; text-decoration: none; color: #007bff; }
    </style>
</head>
<body>
    <div class="form-container">
        <h2>Register for Online Grocery Store</h2>
        
        <c:if test="${not empty error}">
            <div class="error">${error}</div>
        </c:if>
        
        <form action="${pageContext.request.contextPath}/auth/register" method="post" onsubmit="return validateForm()">
            <div class="form-group">
                <label for="name">Full Name: <span style="color: red;">*</span></label>
                <input type="text" id="name" name="name" value="${user.name}" required minlength="2" maxlength="100">
                <small>Enter your full name (2-100 characters)</small>
            </div>
            
            <div class="form-group">
                <label for="email">Email: <span style="color: red;">*</span></label>
                <input type="email" id="email" name="email" value="${user.email}" required maxlength="255">
                <small>Enter a valid email address</small>
            </div>
            
            <div class="form-group">
                <label for="password">Password: <span style="color: red;">*</span></label>
                <input type="password" id="password" name="password" required minlength="6" maxlength="100">
                <small>Password must be at least 6 characters long</small>
            </div>
            
            <div class="form-group">
                <label for="confirmPassword">Confirm Password: <span style="color: red;">*</span></label>
                <input type="password" id="confirmPassword" name="confirmPassword" required>
                <small>Re-enter your password</small>
            </div>
            
            <div class="form-group">
                <label for="address">Address:</label>
                <textarea id="address" name="address" rows="3" maxlength="500">${user.address}</textarea>
                <small>Enter your delivery address (optional)</small>
            </div>
            
            <button type="submit">Register</button>
        </form>
        
        <script>
            function validateForm() {
                const password = document.getElementById('password').value;
                const confirmPassword = document.getElementById('confirmPassword').value;
                
                if (password !== confirmPassword) {
                    alert('Passwords do not match!');
                    return false;
                }
                
                if (password.length < 6) {
                    alert('Password must be at least 6 characters long!');
                    return false;
                }
                
                return true;
            }
        </script>
        
        <div class="nav-links">
            <a href="${pageContext.request.contextPath}/auth/login">Already have an account? Login</a> |
            <a href="${pageContext.request.contextPath}/">Home</a>
        </div>
    </div>
</body>
</html>