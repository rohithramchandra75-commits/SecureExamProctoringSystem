package com.exam.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.exam.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/DashboardStatsServlet")
public class DashboardStatsServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("application/json");

        PrintWriter out = response.getWriter();

        int exams = 0;
        int students = 0;
        int questions = 0;
        int results = 0;

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps;

            ResultSet rs;

            ps = con.prepareStatement("SELECT COUNT(*) FROM exams");
            rs = ps.executeQuery();
            if(rs.next())
                exams = rs.getInt(1);

            ps = con.prepareStatement("SELECT COUNT(*) FROM users WHERE role='STUDENT'");
            rs = ps.executeQuery();
            if(rs.next())
                students = rs.getInt(1);

            ps = con.prepareStatement("SELECT COUNT(*) FROM questions");
            rs = ps.executeQuery();
            if(rs.next())
                questions = rs.getInt(1);

            ps = con.prepareStatement("SELECT COUNT(*) FROM results");
            rs = ps.executeQuery();
            if(rs.next())
                results = rs.getInt(1);

        }

        catch(Exception e){

            e.printStackTrace();

        }

        out.print("{");

        out.print("\"exams\":"+exams+",");

        out.print("\"students\":"+students+",");

        out.print("\"questions\":"+questions+",");

        out.print("\"results\":"+results);

        out.print("}");

    }

}