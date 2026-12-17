package com.alumni.dao;

import java.sql.*;
import java.util.*;

import com.alumni.db.DBUtil;
import com.alumni.model.Alumni;

public class AlumniDAO {

    public boolean login(String username, String password)
            throws Exception {

        Connection con = DBUtil.getConnection();

        String sql = "SELECT * FROM users WHERE username=? AND password=?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, username);
        ps.setString(2, password);

        ResultSet rs = ps.executeQuery();

        boolean result = rs.next();

        rs.close();
        ps.close();
        con.close();

        return result;
    }

    public boolean signup(String username, String password)
            throws Exception {

        Connection con = DBUtil.getConnection();

        String sql = "INSERT INTO users(username,password) VALUES(?,?)";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, username);
        ps.setString(2, password);

        int result = ps.executeUpdate();

        ps.close();
        con.close();

        return result > 0;
    }

    public List<Alumni> getAllAlumni()
            throws Exception {

        List<Alumni> list = new ArrayList<>();

        Connection con = DBUtil.getConnection();

        String sql = "SELECT * FROM alumni";

        PreparedStatement ps = con.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            Alumni a = new Alumni(
                rs.getInt("id"),
                rs.getString("batch"),
                rs.getString("company"),
                rs.getString("city"),
                rs.getString("mentoring")
            );

            list.add(a);
        }

        rs.close();
        ps.close();
        con.close();

        return list;
    }
}