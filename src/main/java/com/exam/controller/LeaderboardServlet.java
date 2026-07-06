package com.exam.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.exam.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/LeaderboardServlet")
public class LeaderboardServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");

        out.println("<title>Leaderboard</title>");

        out.println("<style>");

        out.println("body{margin:0;font-family:Arial;background:#eef2f7;}");

        out.println("header{background:#0d6efd;color:white;padding:20px;text-align:center;}");

        out.println(".container{width:90%;margin:30px auto;}");

        out.println("table{width:100%;border-collapse:collapse;background:white;box-shadow:0 0 10px lightgray;}");

        out.println("th{background:#0d6efd;color:white;padding:15px;}");

        out.println("td{padding:12px;text-align:center;border-bottom:1px solid #ddd;}");

        out.println("tr:hover{background:#f5f5f5;}");

        out.println("button{padding:12px 30px;background:#0d6efd;color:white;border:none;border-radius:5px;cursor:pointer;font-size:16px;}");

        out.println("</style>");

        out.println("</head>");

        out.println("<body>");

        out.println("<header>");

        out.println("<h1>Student Leaderboard</h1>");

        out.println("</header>");

        out.println("<div class='container'>");

        out.println("<table>");

        out.println("<tr>");
        out.println("<th>Rank</th>");
        out.println("<th>Student Name</th>");
        out.println("<th>Exam</th>");
        out.println("<th>Score</th>");
        out.println("<th>Percentage</th>");
        out.println("<th>Status</th>");
        out.println("</tr>");

        try {

            Connection con = DBConnection.getConnection();

            String sql =
            "SELECT u.full_name,e.exam_name,r.score,r.percentage,r.status " +
            "FROM results r " +
            "JOIN users u ON r.user_id=u.id " +
            "JOIN exams e ON r.exam_id=e.exam_id " +
            "ORDER BY r.percentage DESC";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            int rank = 1;

            while(rs.next()){

                out.println("<tr>");

                out.println("<td>"+rank+"</td>");

                out.println("<td>"+rs.getString("full_name")+"</td>");

                out.println("<td>"+rs.getString("exam_name")+"</td>");

                out.println("<td>"+rs.getInt("score")+"</td>");

                out.println("<td>"+String.format("%.2f",rs.getDouble("percentage"))+"%</td>");

                out.println("<td>"+rs.getString("status")+"</td>");

                out.println("</tr>");

                rank++;

            }

        } catch(Exception e){

            e.printStackTrace();

        }

        out.println("</table>");

        out.println("<br><center>");

        out.println("<a href='admin/dashboard.html'>");

        out.println("<button>");

        out.println("Back To Dashboard");

        out.println("</button>");

        out.println("</a>");

        out.println("</center>");

        out.println("</div>");

        out.println("</body>");

        out.println("</html>");

    }

}