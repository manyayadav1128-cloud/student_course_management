package com.scms.studentcoursemanagement.service;

import com.scms.studentcoursemanagement.entity.Course;

import java.util.List;

public interface CourseService {

    Course addCourse(Course course);

    Course updateCourse(Long id, Course course);

    void deleteCourse(Long id);

    Course getCourseById(Long id);

    List<Course> getAllCourses();

}
