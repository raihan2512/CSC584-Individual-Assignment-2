-- Database Name: StudentProfilesDB
-- Database System: Apache Derby
-- Username: app

CREATE TABLE APP.PROFILE (
    studentID VARCHAR(20) NOT NULL,
    name VARCHAR(100),
    programme VARCHAR(100),
    email VARCHAR(100),
    hobbies VARCHAR(255),
    introduction VARCHAR(500),
    PRIMARY KEY (studentID)
);