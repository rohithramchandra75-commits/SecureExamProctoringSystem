package com.exam.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

import com.exam.dao.ResultDAO;
import com.exam.model.Result;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/StudentResultServlet")
public class StudentResultServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    public StudentResultServlet() {
        super();
    }

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        ResultDAO dao = new ResultDAO();

        ArrayList<Result> results = dao.getAllResults();

        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");

        out.println("<title>My Results</title>");

        out.println("<style>");

        out.println("body{");
        out.println("font-family:Arial;");
        out.println("background:#eef2f7;");
        out.println("}");

        out.println("h2{");
        out.println("text-align:center;");
        out.println("color:#0d6efd;");
        out.println("}");

        out.println("table{");
        out.println("width:95%;");
        out.println("margin:auto;");
        out.println("border-collapse:collapse;");
        out.println("background:white;");
        out.println("}");

        out.println("th,td{");
        out.println("padding:12px;");
        out.println("border:1px solid #ccc;");
        out.println("text-align:center;");
        out.println("}");

        out.println("th{");
        out.println("background:#0d6efd;");
        out.println("color:white;");
        out.println("}");

        out.println("button{");
        out.println("padding:10px 20px;");
        out.println("background:#0d6efd;");
        out.println("color:white;");
        out.println("border:none;");
        out.println("border-radius:5px;");
        out.println("cursor:pointer;");
        out.println("}");

        out.println("</style>");

        out.println("</head>");

        out.println("<body>");

        out.println("<h2>My Exam Results</h2>");

        out.println("<table>");

        out.println("<tr>");
        out.println("<th>Exam ID</th>");
        out.println("<th>Score</th>");
        out.println("<th>Total Marks</th>");
        out.println("<th>Percentage</th>");
        out.println("<th>Status</th>");
        out.println("</tr>");

        for(Result r : results){

            out.println("<tr>");

            out.println("<td>"+r.getExamId()+"</td>");
            out.println("<td>"+r.getScore()+"</td>");
            out.println("<td>"+r.getTotalMarks()+"</td>");
            out.println("<td>"+String.format("%.2f",r.getPercentage())+"%</td>");
            out.println("<td>"+r.getStatus()+"</td>");

            out.println("</tr>");

        }

        out.println("</table>");

        out.println("<br>");

        out.println("<center>");

        out.println("<a href='student/dashboard.html'>");

        out.println("<button>");

        out.println("Back");

        out.println("</button>");

        out.println("</a>");

        out.println("</center>");

        out.println("</body>");

        out.println("</html>");

    }

}