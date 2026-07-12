package com.scms.studentcoursemanagement.repository;

import com.scms.studentcoursemanagement.entity.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {

    // Get all enrollments of a particular student (used to show "courses of a student")
    List<Enrollment> findByStudentId(Long studentId);

    // Get all enrollments of a particular course (used to show "students enrolled in a course")
    List<Enrollment> findByCourseId(Long courseId);

    // Check if a student is already enrolled in a particular course (avoid duplicate enrollment)
    Optional<Enrollment> findByStudentIdAndCourseId(Long studentId, Long courseId);

}
