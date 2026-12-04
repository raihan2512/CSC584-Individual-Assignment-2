<%-- 
    Document   : profile
    Created on : 08-Nov-2026, 11:27:17
    Author     : Huawei
--%>

<%@page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@page import="com.profile.model.ProfileBean"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html lang="en">
    <head>
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>User Profile</title>
        <link rel="stylesheet" href="style.css">
    </head>

    <body>
        <div class="container">

            <div class="avatar-container">
                <img src="images/profile.jpg" alt="Profile Picture" class="profile-avatar">
            </div>

            <h2>Personal Profile Details</h2>

            <c:choose>
                <c:when test="${not empty profile}">

                    <div class="success-message">
                        Profile successfully saved!
                    </div>

                    <div class="profile-card">

                        <p><strong>Full Name: </strong>
                            <c:out value="${profile.name}"/>
                        </p>

                        <p><strong>Student ID: </strong>
                            <c:out value="${profile.studentId}"/>
                        </p>

                        <p><strong>Programme: </strong>
                            <c:out value="${profile.programme}"/>
                        </p>

                        <p><strong>Email: </strong>
                            <c:out value="${profile.email}"/>
                        </p>

                        <p><strong>Hobbies: </strong>
                            <c:out value="${profile.hobbies}"/>
                        </p>

                        <p><strong>Self-Introduction: </strong></p>

                        <p class="bio-text">
                            <c:out value="${profile.bio}"/>
                        </p>

                    </div>

                </c:when>

                <c:otherwise>
                    <p>No profile information available.</p>
                </c:otherwise>

            </c:choose>

            <a href="index.html" class="back-btn">Back to Form</a>

            <a href="ProfileServlet" class="view-btn">View All Profiles</a>

        </div>
    </body>
</html>