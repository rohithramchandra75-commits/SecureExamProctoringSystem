package com.exam.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

import com.exam.dao.ExamDAO;
import com.exam.model.Exam;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/AvailableExamServlet")
public class AvailableExamServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    public AvailableExamServlet() {
        super();
    }

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        ExamDAO dao = new ExamDAO();

        ArrayList<Exam> exams = dao.getAllExams();

        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");

        out.println("<title>Available Exams</title>");

        out.println("<style>");

        out.println("body{font-family:Arial;background:#f4f6f9;margin:0;padding:20px;}");

        out.println("h2{text-align:center;color:#0d6efd;}");

        out.println("table{width:95%;margin:auto;border-collapse:collapse;background:white;}");

        out.println("th,td{padding:12px;border:1px solid #ddd;text-align:center;}");

        out.println("th{background:#0d6efd;color:white;}");

        out.println("button{padding:8px 18px;background:#198754;color:white;border:none;border-radius:5px;cursor:pointer;}");

        out.println("button:hover{background:#146c43;}");

        out.println("</style>");

        out.println("</head>");

        out.println("<body>");

        out.println("<h2>Available Exams</h2>");

        out.println("<table>");

        out.println("<tr>");

        out.println("<th>Exam ID</th>");
        out.println("<th>Exam Name</th>");
        out.println("<th>Subject</th>");
        out.println("<th>Duration</th>");
        out.println("<th>Total Marks</th>");
        out.println("<th>Action</th>");

        out.println("</tr>");

        for (Exam exam : exams) {

            out.println("<tr>");

            out.println("<td>" + exam.getExamId() + "</td>");
            out.println("<td>" + exam.getExamName() + "</td>");
            out.println("<td>" + exam.getSubject() + "</td>");
            out.println("<td>" + exam.getDuration() + " Minutes</td>");
            out.println("<td>" + exam.getTotalMarks() + "</td>");

            out.println("<td>");

            out.println("<a href='StartExamServlet?examId=" + exam.getExamId() + "'>");

            out.println("<button>Start Exam</button>");

            out.println("</a>");

            out.println("</td>");

            out.println("</tr>");

        }

        out.println("</table>");

        out.println("<br><center>");

        out.println("<a href='student/dashboard.html'>");

        out.println("<button>Back to Dashboard</button>");

        out.println("</a>");

        out.println("</center>");

        out.println("</body>");
        out.println("</html>");

    }
}