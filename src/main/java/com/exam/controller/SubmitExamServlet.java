package com.exam.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

import com.exam.dao.QuestionDAO;
import com.exam.dao.ResultDAO;
import com.exam.model.Question;
import com.exam.model.Result;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/SubmitExamServlet")
public class SubmitExamServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if(session == null || session.getAttribute("userId") == null){

            response.sendRedirect("login.html");

            return;

        }

        int userId = (Integer) session.getAttribute("userId");

        int examId = Integer.parseInt(request.getParameter("examId"));

        QuestionDAO questionDAO = new QuestionDAO();

        ArrayList<Question> questions = questionDAO.getQuestionsByExamId(examId);

        int score = 0;

        int totalQuestions = questions.size();

        for(Question q : questions){

            String selectedAnswer =
                    request.getParameter("q"+q.getQuestionId());

            if(selectedAnswer != null &&
                    selectedAnswer.equals(q.getCorrectAnswer())){

                score++;

            }

        }

        double percentage = 0;

        if(totalQuestions > 0){

            percentage = (score * 100.0) / totalQuestions;

        }

        String status;

        if(percentage >= 40){

            status = "PASS";

        }else{

            status = "FAIL";

        }

        Result result = new Result();

        result.setUserId(userId);

        result.setExamId(examId);

        result.setScore(score);

        result.setTotalMarks(totalQuestions);

        result.setPercentage(percentage);

        result.setStatus(status);

        ResultDAO dao = new ResultDAO();

        boolean saved = dao.saveResult(result);

        System.out.println("Result Saved = " + saved);

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");

        out.println("<html>");

        out.println("<head>");

        out.println("<title>Exam Result</title>");

        out.println("<style>");

        out.println("body{font-family:Arial;background:#eef2f7;}");

        out.println(".box{width:500px;margin:80px auto;background:white;padding:30px;border-radius:10px;box-shadow:0 0 10px gray;text-align:center;}");

        out.println("button{padding:12px 25px;background:#0d6efd;color:white;border:none;border-radius:5px;font-size:16px;cursor:pointer;}");

        out.println("</style>");

        out.println("</head>");

        out.println("<body>");

        out.println("<div class='box'>");

        out.println("<h1>Exam Submitted Successfully</h1>");

        out.println("<hr>");

        out.println("<h2>Score : " + score + " / " + totalQuestions + "</h2>");

        out.println("<h2>Percentage : " + String.format("%.2f", percentage) + "%</h2>");

        if(status.equals("PASS")){

            out.println("<h2 style='color:green;'>PASS</h2>");

        }else{

            out.println("<h2 style='color:red;'>FAIL</h2>");

        }

        out.println("<br>");

        out.println("<a href='student/dashboard.html'>");

        out.println("<button>");

        out.println("Back To Dashboard");

        out.println("</button>");

        out.println("</a>");

        out.println("</div>");

        out.println("</body>");

        out.println("</html>");

    }

}