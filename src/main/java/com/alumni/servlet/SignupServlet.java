package com.alumni.servlet;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

import com.alumni.dao.AlumniDAO;

@WebServlet("/signup")
public class SignupServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        response.setContentType("text/html");

        try {

            AlumniDAO dao = new AlumniDAO();

            if (dao.signup(username, password)) {

                response.getWriter().println(
                    "<h3>Registration Successful!</h3>" +
                    "<a href='login.html'>Login Here</a>"
                );

            } else {

                response.getWriter().println("Registration Failed");
            }

        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}