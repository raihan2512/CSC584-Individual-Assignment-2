package com.profile.controller;

import com.profile.model.ProfileBean;
import com.profile.dao.ProfileDAO;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/ProfileServlet")
public class ProfileServlet extends HttpServlet {

    private final ProfileDAO dao = new ProfileDAO();

    // Receive and save profile information
    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        // Create ProfileBean object
        ProfileBean profile = new ProfileBean();

        // Receive data from HTML Form
        profile.setStudentId(request.getParameter("studentId"));
        profile.setName(request.getParameter("name"));
        profile.setProgramme(request.getParameter("programme"));
        profile.setEmail(request.getParameter("email"));
        profile.setHobbies(request.getParameter("hobbies"));
        profile.setBio(request.getParameter("bio"));

        // Validate required information
        if (profile.getStudentId() == null
                || profile.getStudentId().trim().isEmpty()
                || profile.getName() == null
                || profile.getName().trim().isEmpty()) {

            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Student ID and Name are required.");
            return;
        }

        try {

            // Insert profile into database
            boolean success = dao.insertProfile(profile);

            if (success) {

                request.setAttribute("profile", profile);

                request.getRequestDispatcher("/profile.jsp")
                        .forward(request, response);

            } else {

                response.sendError(
                        HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                        "Failed to save profile.");
            }

        } catch (SQLException e) {

            if ("23505".equals(e.getSQLState())) {
                response.sendError(
                        HttpServletResponse.SC_CONFLICT,
                        "Student ID already exists.");
            } else {
                throw new ServletException(
                        "Database error.", e);
            }
        }
    }

    // Retrieve all profiles from database
    @Override
protected void doGet(HttpServletRequest request,
        HttpServletResponse response)
        throws ServletException, IOException {

    request.setCharacterEncoding("UTF-8");

    try {

        String keyword = request.getParameter("keyword");

        List<ProfileBean> profiles;

        if (keyword != null && !keyword.trim().isEmpty()) {

            keyword = keyword.trim();

            profiles = dao.searchProfiles(keyword);

        } else {

            profiles = dao.getAllProfiles();
        }

        request.setAttribute("keyword", keyword);
        request.setAttribute("profiles", profiles);

        request.getRequestDispatcher("/viewProfiles.jsp")
                .forward(request, response);

    } catch (SQLException e) {

        throw new ServletException(
                "Unable to retrieve profiles.", e);
    }
}
}