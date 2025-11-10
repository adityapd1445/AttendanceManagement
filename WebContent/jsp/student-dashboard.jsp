<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="java.util.Map" %>
<%@ page import="com.ams.models.Attendance" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%
    if (session.getAttribute("role") == null || !"STUDENT".equals(session.getAttribute("role"))) {
        response.sendRedirect("login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Student Dashboard - AMS</title>
    <link rel="stylesheet" href="assets/style.css">
</head>
<body>
    <div class="dashboard-container">
        <nav class="navbar">
            <div class="nav-brand">AMS - Student</div>
            <div class="nav-user">
                <span>Welcome, <%= session.getAttribute("name") %></span>
                <a href="logout" class="btn btn-secondary">Logout</a>
            </div>
        </nav>
        
        <div class="dashboard-content">
            <h1>My Attendance</h1>
            
            <%
                Map<String, Object> stats = (Map<String, Object>) request.getAttribute("attendanceStats");
                if (stats != null) {
                    double overallPercentage = (Double) stats.get("overall");
                    int totalClasses = (Integer) stats.get("totalClasses");
                    int attendedClasses = (Integer) stats.get("attendedClasses");
                    Map<String, Double> subjectWise = (Map<String, Double>) stats.get("subjectWise");
            %>
            
            <div class="stats-container">
                <div class="stat-card <%= overallPercentage < 75 ? "stat-warning" : "stat-success" %>">
                    <h3>Overall Attendance</h3>
                    <div class="stat-value"><%= String.format("%.2f", overallPercentage) %>%</div>
                    <p><%= attendedClasses %> / <%= totalClasses %> classes</p>
                    <% if (overallPercentage < 75) { %>
                        <div class="alert alert-warning">
                            ⚠️ Your attendance is below 75%
                        </div>
                    <% } %>
                </div>
            </div>
            
            <div class="section">
                <h2>Subject-wise Attendance</h2>
                <div class="subject-grid">
                    <%
                        if (subjectWise != null && !subjectWise.isEmpty()) {
                            for (Map.Entry<String, Double> entry : subjectWise.entrySet()) {
                                String subject = entry.getKey();
                                double percentage = entry.getValue();
                    %>
                    <div class="subject-card">
                        <h3><%= subject %></h3>
                        <div class="progress-bar">
                            <div class="progress-fill <%= percentage < 75 ? "progress-warning" : "progress-success" %>" 
                                 style="width: <%= percentage %>%"></div>
                        </div>
                        <p class="percentage"><%= String.format("%.2f", percentage) %>%</p>
                    </div>
                    <%
                            }
                        } else {
                    %>
                    <p>No attendance records found</p>
                    <%
                        }
                    %>
                </div>
            </div>
            
            <% } else { %>
            <div class="alert alert-info">
                No attendance data available yet
            </div>
            <% } %>
            
            <div class="section">
                <h2>Attendance History</h2>
                <table class="data-table">
                    <thead>
                        <tr>
                            <th>Date</th>
                            <th>Subject</th>
                            <th>Class</th>
                            <th>Status</th>
                        </tr>
                    </thead>
                    <tbody>
                        <%
                            List<Attendance> records = (List<Attendance>) request.getAttribute("attendanceRecords");
                            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                            if (records != null && !records.isEmpty()) {
                                for (Attendance record : records) {
                        %>
                        <tr>
                            <td><%= sdf.format(record.getDate()) %></td>
                            <td><%= record.getSubjectName() %></td>
                            <td><%= record.getClassId() %></td>
                            <td>
                                <span class="badge badge-<%= record.getStatus().toLowerCase() %>">
                                    <%= record.getStatus() %>
                                </span>
                            </td>
                        </tr>
                        <%
                                }
                            } else {
                        %>
                        <tr>
                            <td colspan="4" class="text-center">No attendance records found</td>
                        </tr>
                        <%
                            }
                        %>
                    </tbody>
                </table>
            </div>
        </div>
    </div>
    <script src="assets/script.js"></script>
</body>
</html>