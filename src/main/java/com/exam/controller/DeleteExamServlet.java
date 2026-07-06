package com.exam.controller;

import java.io.IOException;

import com.exam.dao.ExamDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/DeleteExamServlet")
public class DeleteExamServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        ExamDAO dao = new ExamDAO();

        dao.deleteExam(id);

        response.sendRedirect("ViewExamServlet");

    }

}