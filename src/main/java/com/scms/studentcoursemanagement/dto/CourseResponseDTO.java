package com.scms.studentcoursemanagement.dto;

public class CourseResponseDTO {

    private Long id;
    private String courseName;
    private String courseCode;
    private Integer credits;

    public CourseResponseDTO() {
    }

    public CourseResponseDTO(Long id, String courseName, String courseCode, Integer credits) {
        this.id = id;
        this.courseName = courseName;
        this.courseCode = courseCode;
        this.credits = credits;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public Integer getCredits() {
        return credits;
    }

    public void setCredits(Integer credits) {
        this.credits = credits;
    }
}
