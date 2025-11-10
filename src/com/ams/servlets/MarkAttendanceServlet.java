package com.ams.servlets;

import com.ams.models.Attendance;
import com.ams.utils.XMLHandler;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.Date;
import java.util.List;
import java.util.UUID;

public class MarkAttendanceServlet extends HttpServlet {
    private XMLHandler xmlHandler;
    
    @Override
    public void init() throws ServletException {
        xmlHandler = new XMLHandler();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || !"TEACHER".equals(session.getAttribute("role"))) {
            response.sendRedirect("login.jsp");
            return;
        }
        
        String classId = request.getParameter("classId");
        if (classId != null) {
            List<String> students = xmlHandler.getStudentsByClass(classId);
            request.setAttribute("students", students);
            request.setAttribute("classId", classId);
        }
        
        request.getRequestDispatcher("mark-attendance.jsp").forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || !"TEACHER".equals(session.getAttribute("role"))) {
            response.sendRedirect("login.jsp");
            return;
        }
        
        String classId = request.getParameter("classId");
        String subject = request.getParameter("subject");
        String teacherId = (String) session.getAttribute("userId");
        String[] studentIds = request.getParameterValues("studentIds");
        String[] statuses = request.getParameterValues("status");
        
        if (studentIds != null && statuses != null && studentIds.length == statuses.length) {
            for (int i = 0; i < studentIds.length; i++) {
                Attendance attendance = new Attendance();
                attendance.setAttendanceId(UUID.randomUUID().toString());
                attendance.setStudentId(studentIds[i]);
                attendance.setClassId(classId);
                attendance.setSubjectName(subject);
                attendance.setDate(new Date());
                attendance.setStatus(statuses[i]);
                attendance.setMarkedBy(teacherId);
                
                xmlHandler.markAttendance(attendance);
            }
            response.sendRedirect("teacher-dashboard.jsp?message=attendance_marked");
        } else {
            response.sendRedirect("mark-attendance.jsp?error=invalid_data");
        }
    }
}