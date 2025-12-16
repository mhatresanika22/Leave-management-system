package com.lms.dao;

import com.lms.model.Leave;

import java.sql.*;

public class LeaveDaoImpl {
    public void applyLeave(Leave leave) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/lms_db", "root", "root");
            PreparedStatement ps = con.prepareStatement("INSERT INTO leave_requests (user_id, reason, from_date, to_date, status) VALUES (?, ?, ?, ?, 'Pending')");
            ps.setInt(1, leave.getUserId());
            ps.setString(2, leave.getReason());
            ps.setString(3, leave.getFromDate());
            ps.setString(4, leave.getToDate());
            ps.executeUpdate();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
