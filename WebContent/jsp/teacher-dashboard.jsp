<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="java.util.Map" %>
<%
    if (session.getAttribute("role") == null || !"TEACHER".equals(session.getAttribute("role"))) {
        response.sendRedirect("login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Teacher Dashboard - AMS</title>
    <link rel="stylesheet" href="assets/style.css">
</head>
<body>
    <div class="dashboard-container">
        <nav class="navbar">
            <div class="nav-brand">AMS - Teacher</div>
            <div class="nav-user">
                <span>Welcome, <%= session.getAttribute("name") %></span>
                <a href="logout" class="btn btn-secondary">Logout</a>
            </div>
        </nav>
        
        <div class="dashboard-content">
            <h1>Teacher Dashboard</h1>
            
            <% 
                String message = request.getParameter("message");
                if (message != null && "attendance_marked".equals(message)) {
            %>
                <div class="alert alert-success">
                    Attendance marked successfully
                </div>
            <% } %>
            
            <div class="section">
                <h2>Mark Attendance</h2>
                <p>Select a class to mark attendance:</p>
                
                <div class="class-cards">
                    <div class="class-card">
                        <h3>CSE-101</h3>
                        <p>Computer Science Engineering - Year 1</p>
                        <a href="mark-attendance?classId=CSE-101" class="btn btn-primary">Mark Attendance</a>
                    </div>
                </div>
            </div>
            
            <div class="section">
                <h2>Quick Actions</h2>
                <div class="action-buttons">
                    <a href="reports?type=class" class="btn btn-outline">View Class Reports</a>
                    <a href="reports?type=subject" class="btn btn-outline">View Subject Reports</a>
                </div>
            </div>
        </div>
    </div>
    <script src="assets/script.js"></script>
</body>
</html>