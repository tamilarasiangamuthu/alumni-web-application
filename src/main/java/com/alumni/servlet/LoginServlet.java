package com.alumni.servlet;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

import com.alumni.dao.AlumniDAO;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        try {

            AlumniDAO dao = new AlumniDAO();

            if (dao.login(username, password)) {

                HttpSession session = request.getSession();

                session.setAttribute("username", username);

                response.sendRedirect("welcome");

            } else {

                PrintWriter out = response.getWriter();

                out.println("<h3>Invalid username or password!</h3>");
                out.println("<a href='login.html'>Try Again</a>");
            }

        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}