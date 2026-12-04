-- CSC584 Individual Assignment 2
-- Student Profile Management System
-- Database: StudentProfilesDB
-- DBMS: Apache Derby (Java DB)
-- Schema: APP

-- Create and connect to StudentProfilesDB
-- before executing this script.

CREATE TABLE APP.PROFILE (
    studentId VARCHAR(20) NOT NULL,
    name VARCHAR(100),
    programme VARCHAR(100),
    email VARCHAR(100),
    hobbies VARCHAR(255),
    bio VARCHAR(500),
    PRIMARY KEY (studentId)
);

-- Retrieve all student profiles

SELECT * FROM APP.PROFILE;
