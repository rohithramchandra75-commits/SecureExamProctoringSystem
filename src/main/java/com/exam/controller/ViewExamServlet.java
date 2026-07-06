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

@WebServlet("/ViewExamServlet")
public class ViewExamServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        PrintWriter out = response.getWriter();

        ExamDAO dao = new ExamDAO();

        ArrayList<Exam> exams = dao.getAllExams();

        StringBuilder json = new StringBuilder();

        json.append("[");

        for (int i = 0; i < exams.size(); i++) {

            Exam exam = exams.get(i);

            json.append("{");

            json.append("\"examId\":")
                .append(exam.getExamId())
                .append(",");

            json.append("\"examName\":\"")
                .append(escape(exam.getExamName()))
                .append("\",");

            json.append("\"subject\":\"")
                .append(escape(exam.getSubject()))
                .append("\",");

            json.append("\"duration\":")
                .append(exam.getDuration())
                .append(",");

            json.append("\"totalMarks\":")
                .append(exam.getTotalMarks());

            json.append("}");

            if (i != exams.size() - 1) {

                json.append(",");

            }

        }

        json.append("]");

        out.print(json.toString());

    }

    private String escape(String value) {

        if (value == null) {

            return "";

        }

        return value.replace("\\", "\\\\")
                    .replace("\"", "\\\"")
                    .replace("\n", "")
                    .replace("\r", "");

    }

}