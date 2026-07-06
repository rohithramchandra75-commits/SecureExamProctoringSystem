package com.exam.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import com.exam.model.Result;
import com.exam.util.DBConnection;

public class ResultDAO {

    public boolean saveResult(Result result) {

        boolean status = false;

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO results(user_id, exam_id, score, total_marks, percentage, status) VALUES(?,?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, result.getUserId());
            ps.setInt(2, result.getExamId());
            ps.setInt(3, result.getScore());
            ps.setInt(4, result.getTotalMarks());
            ps.setDouble(5, result.getPercentage());
            ps.setString(6, result.getStatus());

            int rows = ps.executeUpdate();

            System.out.println("Rows Inserted = " + rows);

            if (rows > 0) {
                status = true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    public ArrayList<Result> getAllResults() {

        ArrayList<Result> list = new ArrayList<>();

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement("SELECT * FROM results");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Result result = new Result();

                result.setResultId(rs.getInt("result_id"));
                result.setUserId(rs.getInt("user_id"));
                result.setExamId(rs.getInt("exam_id"));
                result.setScore(rs.getInt("score"));
                result.setTotalMarks(rs.getInt("total_marks"));
                result.setPercentage(rs.getDouble("percentage"));
                result.setStatus(rs.getString("status"));

                list.add(result);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}