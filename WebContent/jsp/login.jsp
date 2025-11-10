<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>AMS - Login</title>
    <link rel="stylesheet" href="assets/style.css">
</head>
<body>
    <div class="login-container">
        <div class="login-box">
            <h1>Attendance Management System</h1>
            <h2>Login</h2>
            
            <% 
                String error = request.getParameter("error");
                String message = request.getParameter("message");
                if (error != null) {
            %>
                <div class="alert alert-error">
                    <% if ("invalid_credentials".equals(error)) { %>
                        Invalid username or password
                    <% } else if ("invalid_role".equals(error)) { %>
                        Invalid user role
                    <% } %>
                </div>
            <% } %>
            
            <% if (message != null && "logged_out".equals(message)) { %>
                <div class="alert alert-success">
                    You have been logged out successfully
                </div>
            <% } %>
            
            <form action="login" method="post" class="login-form">
                <div class="form-group">
                    <label for="username">Username:</label>
                    <input type="text" id="username" name="username" required 
                           placeholder="Enter your username">
                </div>
                
                <div class="form-group">
                    <label for="password">Password:</label>
                    <input type="password" id="password" name="password" required 
                           placeholder="Enter your password">
                </div>
                
                <button type="submit" class="btn btn-primary">Login</button>
            </form>
            
            <div class="demo-credentials">
                <h3>Demo Credentials:</h3>
                <p><strong>Admin:</strong> admin / admin123</p>
                <p><strong>Teacher:</strong> teacher1 / teacher123</p>
                <p><strong>Student:</strong> student1 / student123</p>
            </div>
        </div>
    </div>
    <script src="assets/script.js"></script>
</body>
</html>