
# Student Profile Management System

## Student Information

- **Name:** Raihan Afryna binti Raizam
- **Student ID:** 2026118333
- **Programme:** CS240
- **Course:** CSC584
- **Assignment:** Individual Assignment 2

## Project Description

The Student Profile Management System is an enhanced version of the Personal Profile Web Application developed in Individual Assignment 1.
This system allows users to register, store, view and search student profiles through a database. It integrates Java Servlet, JavaBean, JSP and JDBC while implementing the Model-View-Controller (MVC) architecture.

## Technologies Used

- HTML
- CSS
- Java Servlet
- JavaBean
- JavaServer Pages (JSP)
- JSTL
- JDBC
- Apache Derby (Java DB)
- NetBeans IDE 8.2
- GlassFish Server 4.1.1
- JDK 1.8

## Implemented Features

- Student profile registration
- Store profile information in a database
- Display successfully submitted profiles
- View all registered student profiles
- Search profiles by Student ID
- Search profiles by Name
- Reset search results
- Display total profiles found
- Duplicate Student ID prevention
- Consistent and user-friendly interface

## MVC Architecture

| Component | File |
|---|---|
| Model | ProfileBean.java |
| View | profile.jsp, viewProfiles.jsp |
| Controller | ProfileServlet.java |
| Data Access Object | ProfileDAO.java |
| Database Connection | DBConnection.java |

## Database Information

- **Database System:** Apache Derby
- **Database Name:** StudentProfilesDB
- **Schema:** APP
- **Table Name:** PROFILE
- **Port:** 1527
- **Database Username:** app

The database structure is provided in the `database.sql` file.

## How to Run the Application

1. Download or clone this repository.
2. Open the project using NetBeans IDE 8.2.
3. Configure JDK 1.8 and GlassFish Server 4.1.1.
4. Start the Java DB Server.
5. Create a database named StudentProfilesDB.
6. Set the database username and password to match DBConnection.java.
7. Connect to the database.
8. Execute the database.sql script.
9. Ensure the Java DB Driver and JSTL libraries are available.
10. Clean and Build the project.
11. Run the application.

## System Screenshots

### 1. Student Profile Registration Form

![Registration Form](screenshots/registration.png)

### 2. Personal Profile Details

![Personal Profile](screenshots/profile.png)

### 3. All Student Profiles

![All Profiles](screenshots/all-profiles.png)

### 4. Search Profile

![Search Profile](screenshots/search.png)

### 5. Database Records

![Database Records](screenshots/database.png)

## Conclusion

This project successfully enhances the original Personal Profile Web Application into a database-driven Student Profile Management System. The integration of JavaBean, Servlet, JSP and JDBC allows student information to be stored, retrieved and searched efficiently.
