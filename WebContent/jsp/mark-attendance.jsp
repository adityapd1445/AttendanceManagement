<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%
    if (session.getAttribute("role") == null || !"TEACHER".equals(session.getAttribute("role"))) {
        response.sendRedirect("login.jsp");
        return;
    }
    String classId = request.getParameter("classId");
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Mark Attendance - AMS</title>
    <link rel="stylesheet" href="assets/style.css">
</head>
<body>
    <div class="dashboard-container">
        <nav class="navbar">
            <div class="nav-brand">AMS - Mark Attendance</div>
            <div class="nav-user">
                <span>Welcome, <%= session.getAttribute("name") %></span>
                <a href="logout" class="btn btn-secondary">Logout</a>
            </div>
        </nav>
        
        <div class="dashboard-content">
            <div class="breadcrumb">
                <a href="teacher-dashboard.jsp">Dashboard</a> &gt; Mark Attendance
            </div>
            
            <h1>Mark Attendance for Class: <%= classId %></h1>
            
            <form action="mark-attendance" method="post" class="attendance-form">
                <input type="hidden" name="classId" value="<%= classId %>">
                
                <div class="form-group">
                    <label for="subject">Subject:</label>
                    <select id="subject" name="subject" required>
                        <option value="">Select Subject</option>
                        <option value="Java Programming">Java Programming</option>
                        <option value="Data Structures">Data Structures</option>
                        <option value="Database Management">Database Management</option>
                    </select>
                </div>
                
                <div class="attendance-grid">
                    <table class="data-table">
                        <thead>
                            <tr>
                                <th>Student ID</th>
                                <th>Student Name</th>
                                <th>Status</th>
                            </tr>
                        </thead>
                        <tbody>
                            <%
                                List<String> students = (List<String>) request.getAttribute("students");
                                if (students != null && !students.isEmpty()) {
                                    for (String studentId : students) {
                            %>
                            <tr>
                                <td><%= studentId %></td>
                                <td>
                                    <input type="hidden" name="studentIds" value="<%= studentId %>">
                                    <% if ("S001".equals(studentId)) { %>
                                        Ravi Kumar
                                    <% } else { %>
                                        Student <%= studentId %>
                                    <% } %>
                                </td>
                                <td>
                                    <label class="radio-label">
                                        <input type="radio" name="status_<%= studentId %>" value="PRESENT" checked>
                                        Present
                                    </label>
                                    <label class="radio-label">
                                        <input type="radio" name="status_<%= studentId %>" value="ABSENT">
                                        Absent
                                    </label>
                                </td>
                            </tr>
                            <%
                                    }
                                } else {
                            %>
                            <tr>
                                <td colspan="3" class="text-center">No students found in this class</td>
                            </tr>
                            <%
                                }
                            %>
                        </tbody>
                    </table>
                </div>
                
                <div class="form-actions">
                    <button type="submit" class="btn btn-primary">Submit Attendance</button>
                    <a href="teacher-dashboard.jsp" class="btn btn-secondary">Cancel</a>
                </div>
            </form>
        </div>
    </div>
    <script src="assets/script.js"></script>
    <script>
        // Handle radio button selection properly
        document.querySelectorAll('input[type="radio"]').forEach(radio => {
            radio.addEventListener('change', function() {
                const studentId = this.name.replace('status_', '');
                const statusInput = document.createElement('input');
                statusInput.type = 'hidden';
                statusInput.name = 'status';
                statusInput.value = this.value;
                
                // Remove existing hidden input for this student
                const existingInput = document.querySelector(`input[name="status"][data-student="${studentId}"]`);
                if (existingInput) {
                    existingInput.remove();
                }
                
                statusInput.setAttribute('data-student', studentId);
                this.closest('form').appendChild(statusInput);
            });
        });
        
        // Initialize default values
        document.querySelectorAll('input[type="radio"]:checked').forEach(radio => {
            radio.dispatchEvent(new Event('change'));
        });
    </script>
</body>
</html>