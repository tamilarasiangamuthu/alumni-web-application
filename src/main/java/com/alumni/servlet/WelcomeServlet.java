package com.alumni.servlet;

import java.io.*;
import java.util.List;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

import com.alumni.dao.AlumniDAO;
import com.alumni.model.Alumni;

@WebServlet("/welcome")
public class WelcomeServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("username") == null) {

            response.sendRedirect("login.html");
            return;
        }

        PrintWriter out = response.getWriter();

        try {

            AlumniDAO dao = new AlumniDAO();

            List<Alumni> list = dao.getAllAlumni();

            out.println("<html><head><title>Alumni Dashboard</title>");

            out.println("<style>");
            out.println("body{font-family:Arial;background:#eef2f7;}");
            out.println(".box{width:80%;margin:50px auto;");
            out.println("background:white;padding:25px;");
            out.println("border-radius:10px;}");
            out.println("h2{text-align:center;color:#245477;}");
            out.println("table{width:100%;border-collapse:collapse;}");
            out.println("th,td{border:1px solid #ccc;padding:12px;");
            out.println("text-align:center;}");
            out.println("th{background:#245477;color:white;}");
            out.println("a{color:#245477;}");
            out.println("</style></head><body>");

            out.println("<div class='box'>");

            out.println("<h2>Welcome, " +
                session.getAttribute("username") + "!</h2>");

            out.println("<h3>Alumni Management Dashboard</h3>");

            out.println("<p>Registered Alumni Details</p>");

            out.println("<table>");

            out.println("<tr>");
            out.println("<th>ID</th>");
            out.println("<th>Batch</th>");
            out.println("<th>Company</th>");
            out.println("<th>City</th>");
            out.println("<th>Mentoring</th>");
            out.println("</tr>");

            for (Alumni a : list) {

                out.println("<tr>");

                out.println("<td>" + a.getId() + "</td>");
                out.println("<td>" + a.getBatch() + "</td>");
                out.println("<td>" + a.getCompany() + "</td>");
                out.println("<td>" + a.getCity() + "</td>");
                out.println("<td>" + a.getMentoring() + "</td>");

                out.println("</tr>");
            }

            out.println("</table>");

            out.println("<br><a href='logout'>Logout</a>");

            out.println("</div></body></html>");

        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}