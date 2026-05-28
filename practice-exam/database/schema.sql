CREATE DATABASE IF NOT EXISTS practice_exam
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE practice_exam;

CREATE TABLE IF NOT EXISTS students (
    id BIGINT NOT NULL AUTO_INCREMENT,
    full_name VARCHAR(255),
    email VARCHAR(255),
    gpa DOUBLE,
    PRIMARY KEY (id)
);
