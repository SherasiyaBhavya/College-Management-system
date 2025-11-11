package com.student.controller;

import com.student.dao.StudentDAO;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private StudentDAO studentDAO;

    @Override
    public void init() {
        studentDAO = new StudentDAO();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String user = request.getParameter("username");
        String pass = request.getParameter("password");
        
        if (studentDAO.validateAdmin(user, pass)) {
            // Create a session
            HttpSession session = request.getSession();
            session.setAttribute("adminUser", user);
            response.sendRedirect("dashboard.jsp");
        } else {
            // Redirect back to login page with an error
            response.sendRedirect("login.jsp?error=true");
        }
    }
}