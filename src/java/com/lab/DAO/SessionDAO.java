/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lab.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import com.lab.bean.SessionBean;

public class SessionDAO {

    private String jdbcURL = "jdbc:mysql://localhost:3307/drivesmart_db";
    private String jdbcUsername = "root";
    private String jdbcPassword = "admin";

    public Connection getConnection() {
        Connection conn = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return conn;
    }

    public boolean bookSession(SessionBean session) {
        boolean rowInserted = false;

        try {
            Connection conn = getConnection();

            String sql = "INSERT INTO Training_Sessions "
                    + "(student_name, branch_location, lesson_type, status) "
                    + "VALUES (?, ?, ?, ?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, session.getStudentName());
            ps.setString(2, session.getBranchLocation());
            ps.setString(3, session.getLessonType());
            ps.setString(4, session.getStatus());

            rowInserted = ps.executeUpdate() > 0;

            ps.close();
            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return rowInserted;
    }

    public List<SessionBean> getAllSessions() {

        List<SessionBean> list = new ArrayList<>();

        try {
            Connection conn = getConnection();

            String sql = "SELECT * FROM Training_Sessions ORDER BY branch_location ASC";

            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                SessionBean session = new SessionBean();

                session.setId(rs.getInt("session_id"));
                session.setStudentName(rs.getString("student_name"));
                session.setBranchLocation(rs.getString("branch_location"));
                session.setLessonType(rs.getString("lesson_type"));
                session.setStatus(rs.getString("status"));

                list.add(session);
            }

            rs.close();
            stmt.close();
            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}