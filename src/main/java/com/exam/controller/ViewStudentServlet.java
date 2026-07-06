package com.exam.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

import com.exam.dao.UserDAO;
import com.exam.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/ViewStudentServlet")
public class ViewStudentServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        UserDAO dao = new UserDAO();

        ArrayList<User> students = dao.getAllStudents();

        out.println("<!DOCTYPE html>");

        out.println("<html>");

        out.println("<head>");

        out.println("<title>Student Records</title>");

        out.println("<style>");

        out.println("body{font-family:Arial;background:#eef2f7;padding:20px;}");

        out.println("h2{text-align:center;color:#0d6efd;}");

        out.println("table{width:95%;margin:auto;background:white;border-collapse:collapse;}");

        out.println("th,td{border:1px solid #ccc;padding:12px;text-align:center;}");

        out.println("th{background:#0d6efd;color:white;}");

        out.println("button{padding:10px 20px;background:#0d6efd;color:white;border:none;border-radius:5px;cursor:pointer;}");

        out.println("</style>");

        out.println("</head>");

        out.println("<body>");

        out.println("<h2>Registered Students</h2>");

        out.println("<table>");

        out.println("<tr>");

        out.println("<th>ID</th>");
        out.println("<th>Full Name</th>");
        out.println("<th>Email</th>");
        out.println("<th>Role</th>");

        out.println("</tr>");

        for(User user : students){

            out.println("<tr>");

            out.println("<td>"+user.getId()+"</td>");
            out.println("<td>"+user.getFullName()+"</td>");
            out.println("<td>"+user.getEmail()+"</td>");
            out.println("<td>"+user.getRole()+"</td>");

            out.println("</tr>");

        }

        out.println("</table>");

        out.println("<br>");

        out.println("<center>");

        out.println("<a href='admin/dashboard.html'>");

        out.println("<button>");

        out.println("Back To Dashboard");

        out.println("</button>");

        out.println("</a>");

        out.println("</center>");

        out.println("</body>");

        out.println("</html>");

    }

}