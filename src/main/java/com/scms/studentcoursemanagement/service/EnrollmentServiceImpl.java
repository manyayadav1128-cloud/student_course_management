package com.scms.studentcoursemanagement.service;

import com.scms.studentcoursemanagement.dto.CourseResponseDTO;
import com.scms.studentcoursemanagement.dto.StudentResponseDTO;
import com.scms.studentcoursemanagement.entity.Course;
import com.scms.studentcoursemanagement.entity.Enrollment;
import com.scms.studentcoursemanagement.entity.Student;
import com.scms.studentcoursemanagement.exception.ResourceNotFoundException;
import com.scms.studentcoursemanagement.repository.CourseRepository;
import com.scms.studentcoursemanagement.repository.EnrollmentRepository;
import com.scms.studentcoursemanagement.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class EnrollmentServiceImpl implements EnrollmentService {

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Override
    public Enrollment enrollStudent(Long studentId, Long courseId) {

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + studentId));

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id: " + courseId));

        // Prevent duplicate enrollment
        enrollmentRepository.findByStudentIdAndCourseId(studentId, courseId)
                .ifPresent(e -> {
                    throw new IllegalStateException("Student is already enrolled in this course");
                });

        Enrollment enrollment = new Enrollment();
        enrollment.setStudent(student);
        enrollment.setCourse(course);
        enrollment.setEnrollmentDate(LocalDate.now());

        return enrollmentRepository.save(enrollment);
    }

    @Override
    public List<CourseResponseDTO> getCoursesOfStudent(Long studentId) {

        // Make sure student exists first
        studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + studentId));

        List<Enrollment> enrollments = enrollmentRepository.findByStudentId(studentId);

        return enrollments.stream()
                .map(enrollment -> {
                    Course course = enrollment.getCourse();
                    return new CourseResponseDTO(
                            course.getId(),
                            course.getCourseName(),
                            course.getCourseCode(),
                            course.getCredits()
                    );
                })
                .collect(Collectors.toList());
    }

    @Override
    public List<StudentResponseDTO> getStudentsInCourse(Long courseId) {

        // Make sure course exists first
        courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id: " + courseId));

        List<Enrollment> enrollments = enrollmentRepository.findByCourseId(courseId);

        return enrollments.stream()
                .map(enrollment -> {
                    Student student = enrollment.getStudent();
                    return new StudentResponseDTO(
                            student.getId(),
                            student.getName(),
                            student.getEmail(),
                            student.getBranch(),
                            student.getSemester()
                    );
                })
                .collect(Collectors.toList());
    }

}
