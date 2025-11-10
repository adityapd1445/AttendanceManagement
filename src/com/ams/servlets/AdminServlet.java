package com.ams.servlets;

import com.ams.models.User;
import com.ams.utils.XMLHandler;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

public class AdminServlet extends HttpServlet {
    private XMLHandler xmlHandler;
    
    @Override
    public void init() throws ServletException {
        xmlHandler = new XMLHandler();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || !"ADMIN".equals(session.getAttribute("role"))) {
            response.sendRedirect("login.jsp");
            return;
        }
        
        List<User> users = xmlHandler.getAllUsers();
        request.setAttribute("users", users);
        request.getRequestDispatcher("admin-dashboard.jsp").forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || !"ADMIN".equals(session.getAttribute("role"))) {
            response.sendRedirect("login.jsp");
            return;
        }
        
        String action = request.getParameter("action");
        
        if ("addUser".equals(action)) {
            User user = new User();
            user.setUserId(request.getParameter("userId"));
            user.setUsername(request.getParameter("username"));
            user.setPassword(request.getParameter("password"));
            user.setRole(request.getParameter("role"));
            user.setName(request.getParameter("name"));
            user.setEmail(request.getParameter("email"));
            
            boolean success = xmlHandler.addUser(user);
            if (success) {
                response.sendRedirect("admin?message=user_added");
            } else {
                response.sendRedirect("admin?error=add_failed");
            }
        } else {
            response.sendRedirect("admin");
        }
    }
}