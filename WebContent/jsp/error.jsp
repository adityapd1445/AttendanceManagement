<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isErrorPage="true"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Error - AMS</title>
    <link rel="stylesheet" href="assets/style.css">
</head>
<body>
    <div class="login-container">
        <div class="login-box">
            <h1>Oops! Something went wrong</h1>
            <div class="alert alert-error">
                <p><strong>Error:</strong> <%= exception != null ? exception.getMessage() : "An unexpected error occurred" %></p>
            </div>
            <a href="login.jsp" class="btn btn-primary">Back to Login</a>
        </div>
    </div>
</body>
</html>