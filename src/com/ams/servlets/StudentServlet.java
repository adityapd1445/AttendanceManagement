package com.ams.servlets;

import com.ams.models.Attendance;
import com.ams.utils.XMLHandler;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;
import java.util.Map;

public class StudentServlet extends HttpServlet {
    private XMLHandler xmlHandler;
    
    @Override
    public void init() throws ServletException {
        xmlHandler = new XMLHandler();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || !"STUDENT".equals(session.getAttribute("role"))) {
            response.sendRedirect("login.jsp");
            return;
        }
        
        String studentId = (String) session.getAttribute("userId");
        
        List<Attendance> attendanceRecords = xmlHandler.getAttendanceByStudent(studentId);
        Map<String, Object> attendanceStats = xmlHandler.calculateAttendancePercentage(studentId);
        
        request.setAttribute("attendanceRecords", attendanceRecords);
        request.setAttribute("attendanceStats", attendanceStats);
        
        request.getRequestDispatcher("student-dashboard.jsp").forward(request, response);
    }
}