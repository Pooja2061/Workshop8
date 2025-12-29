CREATE DATABASE IF NOT EXISTS student_management_system;
USE student_management_system;

CREATE TABLE IF NOT EXISTS student (
    student_id INT PRIMARY KEY,
    name VARCHAR(100)
);

CREATE TABLE IF NOT EXISTS course (
    course_id INT PRIMARY KEY,
    course_name VARCHAR(100)
);

CREATE TABLE IF NOT EXISTS enrollment (
    student_id INT,
    course_id INT,
    attendance_percentage DOUBLE,
    marks DOUBLE,
    PRIMARY KEY (student_id, course_id)
);
