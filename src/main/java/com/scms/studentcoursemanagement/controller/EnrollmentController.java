package com.scms.studentcoursemanagement.controller;

import com.scms.studentcoursemanagement.dto.CourseResponseDTO;
import com.scms.studentcoursemanagement.dto.StudentResponseDTO;
import com.scms.studentcoursemanagement.entity.Enrollment;
import com.scms.studentcoursemanagement.service.EnrollmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/enrollments")
public class EnrollmentController {

    @Autowired
    private EnrollmentService enrollmentService;

    // Enroll a student into a course
    @PostMapping("/student/{studentId}/course/{courseId}")
    public ResponseEntity<Enrollment> enrollStudent(@PathVariable Long studentId,
                                                      @PathVariable Long courseId) {
        Enrollment enrollment = enrollmentService.enrollStudent(studentId, courseId);
        return new ResponseEntity<>(enrollment, HttpStatus.CREATED);
    }

    // View all courses a student is enrolled in
    @GetMapping("/student/{studentId}/courses")
    public ResponseEntity<List<CourseResponseDTO>> getCoursesOfStudent(@PathVariable Long studentId) {
        List<CourseResponseDTO> courses = enrollmentService.getCoursesOfStudent(studentId);
        return new ResponseEntity<>(courses, HttpStatus.OK);
    }

    // View all students enrolled in a course
    @GetMapping("/course/{courseId}/students")
    public ResponseEntity<List<StudentResponseDTO>> getStudentsInCourse(@PathVariable Long courseId) {
        List<StudentResponseDTO> students = enrollmentService.getStudentsInCourse(courseId);
        return new ResponseEntity<>(students, HttpStatus.OK);
    }

}
