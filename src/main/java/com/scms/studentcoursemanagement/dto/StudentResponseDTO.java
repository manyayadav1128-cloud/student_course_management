package com.scms.studentcoursemanagement.dto;

public class StudentResponseDTO {

    private Long id;
    private String name;
    private String email;
    private String branch;
    private Integer semester;

    public StudentResponseDTO() {
    }

    public StudentResponseDTO(Long id, String name, String email, String branch, Integer semester) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.branch = branch;
        this.semester = semester;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public Integer getSemester() {
        return semester;
    }

    public void setSemester(Integer semester) {
        this.semester = semester;
    }
}
