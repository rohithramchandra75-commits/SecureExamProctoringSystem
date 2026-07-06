package com.exam.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.exam.dao.UserDAO;
import com.exam.model.User;
import com.exam.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/AdminProfileServlet")
public class AdminProfileServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if(session == null || session.getAttribute("userId")==null){

            response.sendRedirect("login.html");
            return;

        }

        int userId = (Integer)session.getAttribute("userId");

        UserDAO dao = new UserDAO();

        User admin = dao.getUserById(userId);

        int students=0;
        int exams=0;
        int questions=0;
        int results=0;

        try{

            Connection con = DBConnection.getConnection();

            PreparedStatement ps;
            ResultSet rs;

            ps=con.prepareStatement("SELECT COUNT(*) FROM users WHERE role='STUDENT'");
            rs=ps.executeQuery();
            if(rs.next()) students=rs.getInt(1);

            ps=con.prepareStatement("SELECT COUNT(*) FROM exams");
            rs=ps.executeQuery();
            if(rs.next()) exams=rs.getInt(1);

            ps=con.prepareStatement("SELECT COUNT(*) FROM questions");
            rs=ps.executeQuery();
            if(rs.next()) questions=rs.getInt(1);

            ps=con.prepareStatement("SELECT COUNT(*) FROM results");
            rs=ps.executeQuery();
            if(rs.next()) results=rs.getInt(1);

        }catch(Exception e){

            e.printStackTrace();

        }

        response.setContentType("text/html");

        PrintWriter out=response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");

        out.println("<title>Admin Profile</title>");

        out.println("<style>");

        out.println("body{margin:0;font-family:Arial;background:#eef2f7;}");

        out.println("header{background:#0d6efd;color:white;padding:20px;text-align:center;}");

        out.println(".container{width:90%;margin:30px auto;}");

        out.println(".profile{background:white;padding:25px;border-radius:10px;box-shadow:0 0 10px lightgray;margin-bottom:25px;}");

        out.println(".cards{display:grid;grid-template-columns:repeat(4,1fr);gap:20px;}");

        out.println(".card{background:white;padding:25px;text-align:center;border-radius:10px;box-shadow:0 0 10px lightgray;}");

        out.println(".card h2{color:#0d6efd;font-size:35px;}");

        out.println("table{width:100%;}");

        out.println("td{padding:10px;font-size:18px;}");

        out.println("button{padding:12px 25px;background:#0d6efd;color:white;border:none;border-radius:5px;font-size:16px;cursor:pointer;}");

        out.println("</style>");

        out.println("</head>");

        out.println("<body>");

        out.println("<header>");
        out.println("<h1>Administrator Profile</h1>");
        out.println("</header>");

        out.println("<div class='container'>");

        out.println("<div class='profile'>");

        out.println("<h2>Profile Details</h2>");

        out.println("<table>");

        out.println("<tr><td><b>Name</b></td><td>"+admin.getFullName()+"</td></tr>");
        out.println("<tr><td><b>Email</b></td><td>"+admin.getEmail()+"</td></tr>");
        out.println("<tr><td><b>Role</b></td><td>"+admin.getRole()+"</td></tr>");
        out.println("<tr><td><b>Admin ID</b></td><td>"+admin.getId()+"</td></tr>");

        out.println("</table>");

        out.println("</div>");

        out.println("<div class='cards'>");

        out.println("<div class='card'><h2>"+students+"</h2><p>Total Students</p></div>");

        out.println("<div class='card'><h2>"+exams+"</h2><p>Total Exams</p></div>");

        out.println("<div class='card'><h2>"+questions+"</h2><p>Total Questions</p></div>");

        out.println("<div class='card'><h2>"+results+"</h2><p>Total Results</p></div>");

        out.println("</div>");

        out.println("<br><center>");

        out.println("<a href='admin/dashboard.html'>");

        out.println("<button>Back To Dashboard</button>");

        out.println("</a>");

        out.println("</center>");

        out.println("</div>");

        out.println("</body>");

        out.println("</html>");

    }

}