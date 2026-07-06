package com.exam.controller;

import java.io.IOException;

import com.exam.dao.QuestionDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/DeleteQuestionServlet")
public class DeleteQuestionServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    public DeleteQuestionServlet() {
        super();
    }

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        try {

            int questionId = Integer.parseInt(request.getParameter("id"));

            QuestionDAO dao = new QuestionDAO();

            boolean status = dao.deleteQuestion(questionId);

            if(status) {

                response.sendRedirect("ViewQuestionServlet");

            }
            else {

                response.getWriter().println("<h2>Unable to Delete Question</h2>");

            }

        }
        catch(Exception e) {

            e.printStackTrace();

            response.getWriter().println("<h2>Error While Deleting Question</h2>");

        }

    }

}