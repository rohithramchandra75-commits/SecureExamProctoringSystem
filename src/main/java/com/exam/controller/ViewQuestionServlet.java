package com.exam.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

import com.exam.dao.QuestionDAO;
import com.exam.model.Question;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/ViewQuestionServlet")
public class ViewQuestionServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    public ViewQuestionServlet() {
        super();
    }

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        QuestionDAO dao = new QuestionDAO();

        ArrayList<Question> list = dao.getAllQuestions();

        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>View Questions</title>");

        out.println("<style>");

        out.println("body{");
        out.println("font-family:Arial;");
        out.println("background:#f4f4f4;");
        out.println("}");

        out.println("table{");
        out.println("width:95%;");
        out.println("margin:auto;");
        out.println("border-collapse:collapse;");
        out.println("background:white;");
        out.println("}");

        out.println("th{");
        out.println("background:#0d6efd;");
        out.println("color:white;");
        out.println("padding:12px;");
        out.println("}");

        out.println("td{");
        out.println("border:1px solid gray;");
        out.println("padding:10px;");
        out.println("text-align:center;");
        out.println("}");

        out.println("h2{");
        out.println("text-align:center;");
        out.println("}");

        out.println("a{");
        out.println("text-decoration:none;");
        out.println("}");

        out.println(".btn{");
        out.println("padding:8px 18px;");
        out.println("background:red;");
        out.println("color:white;");
        out.println("border-radius:5px;");
        out.println("}");

        out.println("</style>");

        out.println("</head>");

        out.println("<body>");

        out.println("<h2>All Questions</h2>");

        out.println("<table>");

        out.println("<tr>");

        out.println("<th>ID</th>");
        out.println("<th>Exam ID</th>");
        out.println("<th>Question</th>");
        out.println("<th>Option1</th>");
        out.println("<th>Option2</th>");
        out.println("<th>Option3</th>");
        out.println("<th>Option4</th>");
        out.println("<th>Answer</th>");
        out.println("<th>Delete</th>");

        out.println("</tr>");

        for (Question q : list) {

            out.println("<tr>");

            out.println("<td>" + q.getQuestionId() + "</td>");
            out.println("<td>" + q.getExamId() + "</td>");
            out.println("<td>" + q.getQuestion() + "</td>");
            out.println("<td>" + q.getOption1() + "</td>");
            out.println("<td>" + q.getOption2() + "</td>");
            out.println("<td>" + q.getOption3() + "</td>");
            out.println("<td>" + q.getOption4() + "</td>");
            out.println("<td>" + q.getCorrectAnswer() + "</td>");

            out.println("<td>");

            out.println("<a class='btn' href='DeleteQuestionServlet?id="
                    + q.getQuestionId() + "'>Delete</a>");

            out.println("</td>");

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