package com.exam.controller;

import java.io.IOException;

import com.exam.dao.ExamDAO;
import com.exam.model.Exam;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/StartExamServlet")
public class StartExamServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    public StartExamServlet() {
        super();
    }

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        // Check Login
        if (session == null || session.getAttribute("userId") == null) {

            response.sendRedirect("login.html");
            return;

        }

        // Read Exam ID
        String examIdParam = request.getParameter("examId");

        if (examIdParam == null || examIdParam.isEmpty()) {

            response.getWriter().println("Invalid Exam ID");
            return;

        }

        int examId = Integer.parseInt(examIdParam);

        ExamDAO dao = new ExamDAO();

        Exam exam = dao.getExamById(examId);

        if (exam == null) {

            response.getWriter().println("Exam Not Found");
            return;

        }

        // Store Exam Information

        session.setAttribute("currentExamId", exam.getExamId());

        session.setAttribute("currentExamName", exam.getExamName());

        session.setAttribute("examDuration", exam.getDuration());

        // Redirect to Professional Exam Page

        response.sendRedirect(

                "student/exam.html?examId=" + exam.getExamId()

        );

    }

}