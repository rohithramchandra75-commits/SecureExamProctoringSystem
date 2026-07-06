package com.exam.controller;

import java.io.IOException;
import java.io.PrintWriter;

import com.exam.dao.UserDAO;
import com.exam.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/StudentProfileServlet")
public class StudentProfileServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if(session == null){

            response.sendRedirect("login.html");

            return;

        }

        Integer userId = (Integer)session.getAttribute("userId");

        if(userId == null){

            response.sendRedirect("login.html");

            return;

        }

        UserDAO dao = new UserDAO();

        User user = dao.getUserById(userId);

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");

        out.println("<html>");

        out.println("<head>");

        out.println("<title>Student Profile</title>");

        out.println("<style>");

        out.println("body{font-family:Arial;background:#eef2f7;}");

        out.println(".card{width:500px;margin:60px auto;background:white;padding:30px;border-radius:10px;box-shadow:0 0 10px gray;}");

        out.println("h2{text-align:center;color:#0d6efd;}");

        out.println("table{width:100%;}");

        out.println("td{padding:12px;font-size:18px;}");

        out.println("button{padding:12px 25px;background:#0d6efd;color:white;border:none;border-radius:5px;font-size:16px;cursor:pointer;}");

        out.println("</style>");

        out.println("</head>");

        out.println("<body>");

        out.println("<div class='card'>");

        out.println("<h2>Student Profile</h2>");

        out.println("<table>");

        out.println("<tr><td><b>Name</b></td><td>"+user.getFullName()+"</td></tr>");

        out.println("<tr><td><b>Email</b></td><td>"+user.getEmail()+"</td></tr>");

        out.println("<tr><td><b>Role</b></td><td>"+user.getRole()+"</td></tr>");

        out.println("<tr><td><b>User ID</b></td><td>"+user.getId()+"</td></tr>");

        out.println("</table>");

        out.println("<br><center>");

        out.println("<a href='student/dashboard.html'>");

        out.println("<button>Back To Dashboard</button>");

        out.println("</a>");

        out.println("</center>");

        out.println("</div>");

        out.println("</body>");

        out.println("</html>");

    }

}