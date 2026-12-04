<%@page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>All Student Profiles</title>
    <link rel="stylesheet" href="style.css">
</head>

<body>
    <div class="container profiles-container">
        <h2>All Student Profiles</h2>
        <p class="page-description">
            View all registered student profiles.
        </p>
        
        <form action="ProfileServlet" method="GET" class="search-form">

            <input type="text" name="keyword" class="search-input" placeholder="Search by Student ID or Name..." value="<c:out value='${keyword}'/>">

        <button type="submit" class="search-btn">
            Search
        </button>

    <a href="ProfileServlet" class="reset-btn">
        Reset
    </a>

        </form>
            
        <p class="result-count">
            Total profiles found: ${profiles.size()}
        </p>

        <c:choose>
            <c:when test="${not empty profiles}">
                <div class="table-container">
                    
                    <table class="profile-table">
                        <thead>
                            <tr>
                                <th>No.</th>
                                <th>Student ID</th>
                                <th>Full Name</th>
                                <th>Programme</th>
                                <th>Email</th>
                                <th>Hobbies</th>
                                <th>Self-Introduction</th>
                            </tr>
                        </thead>

                        <tbody>
                            <c:forEach var="profile"
                                       items="${profiles}"
                                       varStatus="status">
                                <tr>
                                    <td>${status.count}</td>
                                    <td><c:out value="${profile.studentId}"/></td>
                                    <td><c:out value="${profile.name}"/></td>
                                    <td><c:out value="${profile.programme}"/></td>
                                    <td><c:out value="${profile.email}"/></td>
                                    <td><c:out value="${profile.hobbies}"/></td>
                                    <td><c:out value="${profile.bio}"/></td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>

                </div>
            </c:when>
            
            <c:otherwise>
                <div class="empty-message">
                    No matching student profiles found.
                </div>
            </c:otherwise>
        </c:choose>

        <a href="index.html" class="view-btn">
            Back to Form
        </a>
    </div>
</body>
</html>