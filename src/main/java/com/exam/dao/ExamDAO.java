package com.exam.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import com.exam.model.Exam;
import com.exam.util.DBConnection;

public class ExamDAO {

    // ============================
    // Create Exam
    // ============================

    public boolean createExam(Exam exam) {

        boolean status = false;

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO exams(exam_name,subject,duration,total_marks) VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, exam.getExamName());
            ps.setString(2, exam.getSubject());
            ps.setInt(3, exam.getDuration());
            ps.setInt(4, exam.getTotalMarks());

            int rows = ps.executeUpdate();

            if (rows > 0) {

                status = true;

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return status;

    }

    // ============================
    // Get All Exams
    // ============================

    public ArrayList<Exam> getAllExams() {

        ArrayList<Exam> list = new ArrayList<>();

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "SELECT * FROM exams");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Exam exam = new Exam();

                exam.setExamId(rs.getInt("exam_id"));
                exam.setExamName(rs.getString("exam_name"));
                exam.setSubject(rs.getString("subject"));
                exam.setDuration(rs.getInt("duration"));
                exam.setTotalMarks(rs.getInt("total_marks"));

                list.add(exam);

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return list;

    }

    // ============================
    // Get Exam By ID
    // ============================

    public Exam getExamById(int examId) {

        Exam exam = null;

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(

                    "SELECT * FROM exams WHERE exam_id=?");

            ps.setInt(1, examId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                exam = new Exam();

                exam.setExamId(rs.getInt("exam_id"));
                exam.setExamName(rs.getString("exam_name"));
                exam.setSubject(rs.getString("subject"));
                exam.setDuration(rs.getInt("duration"));
                exam.setTotalMarks(rs.getInt("total_marks"));

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return exam;

    }

    // ============================
    // Delete Exam
    // ============================

    public boolean deleteExam(int examId) {

        boolean status = false;

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(

                    "DELETE FROM exams WHERE exam_id=?");

            ps.setInt(1, examId);

            if (ps.executeUpdate() > 0) {

                status = true;

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return status;

    }

}