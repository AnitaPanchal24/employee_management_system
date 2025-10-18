CREATE DATABASE IF NOT EXISTS EmployeeDB;
USE EmployeeDB;

CREATE TABLE Department(
    dept_id INT PRIMARY KEY AUTO_INCREMENT,
    dept_name VARCHAR(50) NOT NULL
);

CREATE TABLE Employee(
    eid INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(50) NOT NULL,
    dob DATE,
    address VARCHAR(100),
    dept_id INT,
    FOREIGN KEY (dept_id) REFERENCES Department(dept_id)
);

CREATE TABLE Salary(
    salary_id INT PRIMARY KEY AUTO_INCREMENT,
    eid INT,
    basic INT,
    bonus INT,
    FOREIGN KEY (eid) REFERENCES Employee(eid)
);

CREATE TABLE Project(
    proj_id INT PRIMARY KEY AUTO_INCREMENT,
    proj_name VARCHAR(50) NOT NULL,
    eid INT,
    FOREIGN KEY (eid) REFERENCES Employee(eid)
);

CREATE TABLE Attendance(
    att_id INT PRIMARY KEY AUTO_INCREMENT,
    eid INT,
    att_date DATE,
    status VARCHAR(10),
    FOREIGN KEY (eid) REFERENCES Employee(eid)
);
