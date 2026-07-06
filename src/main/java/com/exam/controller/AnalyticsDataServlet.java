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

@WebServlet("/AnalyticsDataServlet")
public class AnalyticsDataServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("application/json");

        PrintWriter out = response.getWriter();

        int totalStudents = 0;
        int totalExams = 0;
        int totalQuestions = 0;
        int totalResults = 0;
        int passCount = 0;
        int failCount = 0;

        StringBuilder examNames = new StringBuilder();
        StringBuilder examCounts = new StringBuilder();

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps;
            ResultSet rs;

            // Total Students
            ps = con.prepareStatement(
                    "SELECT COUNT(*) FROM users WHERE role='STUDENT'");
            rs = ps.executeQuery();
            if (rs.next())
                totalStudents = rs.getInt(1);

            // Total Exams
            ps = con.prepareStatement(
                    "SELECT COUNT(*) FROM exams");
            rs = ps.executeQuery();
            if (rs.next())
                totalExams = rs.getInt(1);

            // Total Questions
            ps = con.prepareStatement(
                    "SELECT COUNT(*) FROM questions");
            rs = ps.executeQuery();
            if (rs.next())
                totalQuestions = rs.getInt(1);

            // Total Results
            ps = con.prepareStatement(
                    "SELECT COUNT(*) FROM results");
            rs = ps.executeQuery();
            if (rs.next())
                totalResults = rs.getInt(1);

            // PASS Count
            ps = con.prepareStatement(
                    "SELECT COUNT(*) FROM results WHERE status='PASS'");
            rs = ps.executeQuery();
            if (rs.next())
                passCount = rs.getInt(1);

            // FAIL Count
            ps = con.prepareStatement(
                    "SELECT COUNT(*) FROM results WHERE status='FAIL'");
            rs = ps.executeQuery();
            if (rs.next())
                failCount = rs.getInt(1);

            // Students Per Exam
            ps = con.prepareStatement(
                    "SELECT e.exam_name, COUNT(r.result_id) total " +
                    "FROM exams e " +
                    "LEFT JOIN results r ON e.exam_id=r.exam_id " +
                    "GROUP BY e.exam_id");

            rs = ps.executeQuery();

            while (rs.next()) {

                if (examNames.length() > 0) {

                    examNames.append(",");
                    examCounts.append(",");

                }

                examNames.append("\"")
                         .append(rs.getString("exam_name"))
                         .append("\"");

                examCounts.append(rs.getInt("total"));

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        String json = "{"
                + "\"totalStudents\":" + totalStudents + ","
                + "\"totalExams\":" + totalExams + ","
                + "\"totalQuestions\":" + totalQuestions + ","
                + "\"totalResults\":" + totalResults + ","
                + "\"passCount\":" + passCount + ","
                + "\"failCount\":" + failCount + ","
                + "\"examNames\":[" + examNames.toString() + "],"
                + "\"examCounts\":[" + examCounts.toString() + "]"
                + "}";

        out.print(json);

    }

}