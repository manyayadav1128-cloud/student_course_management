package com.scms.studentcoursemanagement.service;

import com.scms.studentcoursemanagement.dto.CourseResponseDTO;
import com.scms.studentcoursemanagement.dto.StudentResponseDTO;
import com.scms.studentcoursemanagement.entity.Enrollment;

import java.util.List;

public interface EnrollmentService {

    Enrollment enrollStudent(Long studentId, Long courseId);

    List<CourseResponseDTO> getCoursesOfStudent(Long studentId);

    List<StudentResponseDTO> getStudentsInCourse(Long courseId);

}
