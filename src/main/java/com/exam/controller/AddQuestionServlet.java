package com.exam.controller;

import java.io.IOException;

import com.exam.dao.QuestionDAO;
import com.exam.model.Question;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/AddQuestionServlet")
public class AddQuestionServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    public AddQuestionServlet() {
        super();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {

            System.out.println("===== Add Question Servlet Called =====");

            String examId = request.getParameter("examId");
            String questionText = request.getParameter("question");
            String option1 = request.getParameter("option1");
            String option2 = request.getParameter("option2");
            String option3 = request.getParameter("option3");
            String option4 = request.getParameter("option4");
            String correctAnswer = request.getParameter("correctAnswer");

            System.out.println("Exam ID : " + examId);
            System.out.println("Question : " + questionText);
            System.out.println("Option1 : " + option1);
            System.out.println("Option2 : " + option2);
            System.out.println("Option3 : " + option3);
            System.out.println("Option4 : " + option4);
            System.out.println("Correct Answer : " + correctAnswer);

            Question question = new Question();

            question.setExamId(Integer.parseInt(examId));
            question.setQuestion(questionText);
            question.setOption1(option1);
            question.setOption2(option2);
            question.setOption3(option3);
            question.setOption4(option4);
            question.setCorrectAnswer(correctAnswer);

            QuestionDAO dao = new QuestionDAO();

            boolean status = dao.addQuestion(question);

            System.out.println("Insert Status = " + status);

            if (status) {

                response.getWriter().println("<h2>Question Added Successfully</h2>");

            } else {

                response.getWriter().println("<h2>Question Not Added</h2>");

            }

        } catch (Exception e) {

            e.printStackTrace();

            response.getWriter().println("<h2>Exception Occurred</h2>");
            response.getWriter().println("<pre>");
            e.printStackTrace(response.getWriter());
            response.getWriter().println("</pre>");

        }

    }
}