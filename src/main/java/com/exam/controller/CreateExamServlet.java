package com.exam.controller;

import java.io.IOException;

import com.exam.dao.ExamDAO;
import com.exam.model.Exam;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/CreateExamServlet")
public class CreateExamServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String examName = request.getParameter("examName");
        String subject = request.getParameter("subject");
        int duration = Integer.parseInt(request.getParameter("duration"));
        int totalMarks = Integer.parseInt(request.getParameter("totalMarks"));

        Exam exam = new Exam();

        exam.setExamName(examName);
        exam.setSubject(subject);
        exam.setDuration(duration);
        exam.setTotalMarks(totalMarks);

        ExamDAO dao = new ExamDAO();

        if (dao.createExam(exam)) {

            response.sendRedirect("admin/view_exam.html");

        } else {

            response.getWriter().println("<h2>Exam Creation Failed!</h2>");
        }
    }
}