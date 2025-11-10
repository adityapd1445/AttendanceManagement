package com.ams.servlets;

import com.ams.utils.XMLHandler;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;
import java.util.Map;

public class TeacherServlet extends HttpServlet {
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
        
        String action = request.getParameter("action");
        
        if ("getClasses".equals(action)) {
            List<Map<String, String>> classes = xmlHandler.getClassesWithSubjects();
            request.setAttribute("classes", classes);
            request.getRequestDispatcher("teacher-dashboard.jsp").forward(request, response);
        } else {
            response.sendRedirect("teacher-dashboard.jsp");
        }
    }
}