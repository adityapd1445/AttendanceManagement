package com.ams.servlets;

import com.ams.models.User;
import com.ams.utils.XMLHandler;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

public class LoginServlet extends HttpServlet {
    private XMLHandler xmlHandler;
    
    @Override
    public void init() throws ServletException {
        xmlHandler = new XMLHandler();
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        
        User user = xmlHandler.authenticateUser(username, password);
        
        if (user != null) {
            HttpSession session = request.getSession();
            session.setAttribute("user", user);
            session.setAttribute("userId", user.getUserId());
            session.setAttribute("username", user.getUsername());
            session.setAttribute("role", user.getRole());
            session.setAttribute("name", user.getName());
            
            // Redirect based on role
            switch (user.getRole()) {
                case "ADMIN":
                    response.sendRedirect("admin-dashboard.jsp");
                    break;
                case "TEACHER":
                    response.sendRedirect("teacher-dashboard.jsp");
                    break;
                case "STUDENT":
                    response.sendRedirect("student-dashboard.jsp");
                    break;
                default:
                    response.sendRedirect("login.jsp?error=invalid_role");
            }
        } else {
            response.sendRedirect("login.jsp?error=invalid_credentials");
        }
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        response.sendRedirect("login.jsp");
    }
}