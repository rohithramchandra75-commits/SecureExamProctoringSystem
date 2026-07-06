package com.exam.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

import com.exam.dao.ExamDAO;
import com.exam.dao.QuestionDAO;
import com.exam.model.Exam;
import com.exam.model.Question;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/StartExamDataServlet")
public class StartExamDataServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        PrintWriter out = response.getWriter();

        int examId = Integer.parseInt(request.getParameter("examId"));

        ExamDAO examDAO = new ExamDAO();
        QuestionDAO questionDAO = new QuestionDAO();

        Exam exam = examDAO.getExamById(examId);

        ArrayList<Question> questions =
                questionDAO.getQuestionsByExamId(examId);

        StringBuilder json = new StringBuilder();

        json.append("{");

        json.append("\"examId\":")
            .append(exam.getExamId())
            .append(",");

        json.append("\"examName\":\"")
            .append(exam.getExamName())
            .append("\",");

        json.append("\"duration\":")
            .append(exam.getDuration())
            .append(",");

        json.append("\"questions\":[");

        for(int i=0;i<questions.size();i++){

            Question q = questions.get(i);

            json.append("{");

            json.append("\"questionId\":")
                .append(q.getQuestionId())
                .append(",");

            json.append("\"question\":\"")
                .append(escape(q.getQuestion()))
                .append("\",");

            json.append("\"option1\":\"")
                .append(escape(q.getOption1()))
                .append("\",");

            json.append("\"option2\":\"")
                .append(escape(q.getOption2()))
                .append("\",");

            json.append("\"option3\":\"")
                .append(escape(q.getOption3()))
                .append("\",");

            json.append("\"option4\":\"")
                .append(escape(q.getOption4()))
                .append("\"");

            json.append("}");

            if(i != questions.size()-1){

                json.append(",");

            }

        }

        json.append("]");

        json.append("}");

        out.print(json.toString());

    }

    private String escape(String text){

        if(text == null){

            return "";

        }

        return text.replace("\\", "\\\\")
                   .replace("\"", "\\\"")
                   .replace("\n", "")
                   .replace("\r", "");

    }

}