/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.profile.dao;

import com.profile.model.ProfileBean;
import com.profile.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProfileDAO {

    // Insert profile into database
    public boolean insertProfile(ProfileBean profile)
            throws SQLException {

        String sql = "INSERT INTO APP.PROFILE "
                + "(studentId, name, programme, email, "
                + "hobbies, bio) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, profile.getStudentId());
            ps.setString(2, profile.getName());
            ps.setString(3, profile.getProgramme());
            ps.setString(4, profile.getEmail());
            ps.setString(5, profile.getHobbies());
            ps.setString(6, profile.getBio());

            return ps.executeUpdate() > 0;
        }
    }

    // Retrieve all profiles from database
    public List<ProfileBean> getAllProfiles()
            throws SQLException {

        List<ProfileBean> profiles = new ArrayList<>();

        String sql = "SELECT * FROM APP.PROFILE";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                ProfileBean profile = new ProfileBean();

                profile.setStudentId(rs.getString("studentId"));
                profile.setName(rs.getString("name"));
                profile.setProgramme(rs.getString("programme"));
                profile.setEmail(rs.getString("email"));
                profile.setHobbies(rs.getString("hobbies"));
                profile.setBio(rs.getString("bio"));

                profiles.add(profile);
            }
        }

        return profiles;
    }
    
    // Search profiles by Student ID or Name
public List<ProfileBean> searchProfiles(String keyword)
        throws SQLException {

    List<ProfileBean> profiles = new ArrayList<>();

    String sql = "SELECT * FROM APP.PROFILE "
            + "WHERE studentID LIKE ? "
            + "OR LOWER(name) LIKE ?";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setString(1, "%" + keyword + "%");
        ps.setString(2, "%" + keyword.toLowerCase() + "%");

        try (ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                ProfileBean profile = new ProfileBean();

                profile.setStudentId(rs.getString("studentId"));
                profile.setName(rs.getString("name"));
                profile.setProgramme(rs.getString("programme"));
                profile.setEmail(rs.getString("email"));
                profile.setHobbies(rs.getString("hobbies"));
                profile.setBio(rs.getString("bio"));

                profiles.add(profile);
            }
        }
    }

    return profiles;
}
}
