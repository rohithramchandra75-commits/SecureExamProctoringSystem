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

@WebServlet("/AnalyticsServlet")
public class AnalyticsServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        int totalStudents = 0;
        int totalExams = 0;
        int totalQuestions = 0;
        int totalResults = 0;
        int passCount = 0;
        int failCount = 0;

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps;

            ResultSet rs;

            // Students
            ps = con.prepareStatement(
                    "SELECT COUNT(*) FROM users WHERE role='STUDENT'");
            rs = ps.executeQuery();
            if (rs.next())
                totalStudents = rs.getInt(1);

            // Exams
            ps = con.prepareStatement(
                    "SELECT COUNT(*) FROM exams");
            rs = ps.executeQuery();
            if (rs.next())
                totalExams = rs.getInt(1);

            // Questions
            ps = con.prepareStatement(
                    "SELECT COUNT(*) FROM questions");
            rs = ps.executeQuery();
            if (rs.next())
                totalQuestions = rs.getInt(1);

            // Results
            ps = con.prepareStatement(
                    "SELECT COUNT(*) FROM results");
            rs = ps.executeQuery();
            if (rs.next())
                totalResults = rs.getInt(1);

            // Pass
            ps = con.prepareStatement(
                    "SELECT COUNT(*) FROM results WHERE status='PASS'");
            rs = ps.executeQuery();
            if (rs.next())
                passCount = rs.getInt(1);

            // Fail
            ps = con.prepareStatement(
                    "SELECT COUNT(*) FROM results WHERE status='FAIL'");
            rs = ps.executeQuery();
            if (rs.next())
                failCount = rs.getInt(1);

        } catch (Exception e) {

            e.printStackTrace();

        }

        out.println("<!DOCTYPE html>");

        out.println("<html>");

        out.println("<head>");

        out.println("<title>Analytics Dashboard</title>");

        out.println("<style>");

        out.println("body{font-family:Arial;background:#eef2f7;}");

        out.println("h1{text-align:center;color:#0d6efd;}");

        out.println(".container{width:90%;margin:auto;}");

        out.println(".cards{display:grid;grid-template-columns:repeat(3,1fr);gap:20px;}");

        out.println(".card{background:white;padding:30px;text-align:center;border-radius:10px;box-shadow:0 0 10px gray;}");

        out.println(".number{font-size:40px;color:#0d6efd;font-weight:bold;}");

        out.println("button{padding:12px 25px;background:#0d6efd;color:white;border:none;border-radius:5px;font-size:16px;cursor:pointer;}");

        out.println("</style>");

        out.println("</head>");

        out.println("<body>");

        out.println("<h1>Admin Analytics Dashboard</h1>");

        out.println("<div class='container'>");

        out.println("<div class='cards'>");

        out.println("<div class='card'><h2>Total Students</h2><div class='number'>" + totalStudents + "</div></div>");

        out.println("<div class='card'><h2>Total Exams</h2><div class='number'>" + totalExams + "</div></div>");

        out.println("<div class='card'><h2>Total Questions</h2><div class='number'>" + totalQuestions + "</div></div>");

        out.println("<div class='card'><h2>Results Published</h2><div class='number'>" + totalResults + "</div></div>");

        out.println("<div class='card'><h2>Students Passed</h2><div class='number'>" + passCount + "</div></div>");

        out.println("<div class='card'><h2>Students Failed</h2><div class='number'>" + failCount + "</div></div>");

        out.println("</div>");

        out.println("<br><center>");

        out.println("<a href='admin/dashboard.html'>");

        out.println("<button>Back to Dashboard</button>");

        out.println("</a>");

        out.println("</center>");

        out.println("</div>");

        out.println("</body>");

        out.println("</html>");

    }

}