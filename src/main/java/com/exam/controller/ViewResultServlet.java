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

@WebServlet("/ViewResultServlet")
public class ViewResultServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    public ViewResultServlet() {
        super();
    }

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        ResultDAO dao = new ResultDAO();

        ArrayList<Result> list = dao.getAllResults();

        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>View Results</title>");

        out.println("<style>");

        out.println("body{font-family:Arial;background:#f4f6f9;padding:20px;}");

        out.println("h2{text-align:center;color:#0d6efd;}");

        out.println("table{width:95%;margin:auto;border-collapse:collapse;background:white;}");

        out.println("th,td{border:1px solid #ccc;padding:12px;text-align:center;}");

        out.println("th{background:#0d6efd;color:white;}");

        out.println("button{padding:10px 20px;background:#0d6efd;color:white;border:none;border-radius:5px;cursor:pointer;}");

        out.println("</style>");

        out.println("</head>");
        out.println("<body>");

        out.println("<h2>Student Results</h2>");

        out.println("<table>");

        out.println("<tr>");

        out.println("<th>Result ID</th>");
        out.println("<th>User ID</th>");
        out.println("<th>Exam ID</th>");
        out.println("<th>Score</th>");
        out.println("<th>Total Marks</th>");
        out.println("<th>Percentage</th>");
        out.println("<th>Status</th>");

        out.println("</tr>");

        for(Result r : list){

            out.println("<tr>");

            out.println("<td>"+r.getResultId()+"</td>");
            out.println("<td>"+r.getUserId()+"</td>");
            out.println("<td>"+r.getExamId()+"</td>");
            out.println("<td>"+r.getScore()+"</td>");
            out.println("<td>"+r.getTotalMarks()+"</td>");
            out.println("<td>"+String.format("%.2f", r.getPercentage())+"%</td>");
            out.println("<td>"+r.getStatus()+"</td>");

            out.println("</tr>");

        }

        out.println("</table>");

        out.println("<br>");

        out.println("<center>");

        out.println("<a href='admin/dashboard.html'>");

        out.println("<button>Back to Dashboard</button>");

        out.println("</a>");

        out.println("</center>");

        out.println("</body>");

        out.println("</html>");

    }

}