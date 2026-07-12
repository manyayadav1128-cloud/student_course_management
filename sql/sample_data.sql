-- Run this AFTER starting the Spring Boot app at least once,
-- so that Hibernate has already auto-created the tables.

CREATE DATABASE IF NOT EXISTS scms_db;
USE scms_db;

-- Sample Students
INSERT INTO students (name, email, branch, semester) VALUES
('Aarav Sharma', 'aarav.sharma@example.com', 'Computer Science', 5),
('Priya Verma', 'priya.verma@example.com', 'Information Technology', 3),
('Rohan Gupta', 'rohan.gupta@example.com', 'Computer Science', 5),
('Sneha Iyer', 'sneha.iyer@example.com', 'Electronics', 4);

-- Sample Courses
INSERT INTO courses (course_name, course_code, credits) VALUES
('Data Structures and Algorithms', 'CS201', 4),
('Database Management Systems', 'CS301', 4),
('Operating Systems', 'CS302', 3),
('Web Development', 'IT202', 3);

-- Sample Enrollments
-- NOTE: Check actual generated IDs with "SELECT * FROM students;" and
-- "SELECT * FROM courses;" first, and adjust these values if needed.
INSERT INTO enrollments (student_id, course_id, enrollment_date) VALUES
(1, 1, '2026-01-15'),
(1, 2, '2026-01-15'),
(2, 4, '2026-01-16'),
(3, 1, '2026-01-17'),
(3, 3, '2026-01-17'),
(4, 2, '2026-01-18');

-- Verification queries
SELECT * FROM students;
SELECT * FROM courses;

SELECT
    s.name AS student_name,
    c.course_name AS course_name,
    e.enrollment_date
FROM enrollments e
JOIN students s ON e.student_id = s.id
JOIN courses c ON e.course_id = c.id;
