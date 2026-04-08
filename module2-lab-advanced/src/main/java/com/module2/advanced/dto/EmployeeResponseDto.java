package com.module2.advanced.dto;

public class EmployeeResponseDto {

    private Long id;
    private String fullName;
    private String email;
    private Double salary;
    private Long departmentId;
    private String departmentName;

    public EmployeeResponseDto() {
    }

    public EmployeeResponseDto(Long id, String fullName, String email, Double salary, Long departmentId, String departmentName) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.salary = salary;
        this.departmentId = departmentId;
        this.departmentName = departmentName;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Double getSalary() {
        return salary;
    }

    public void setSalary(Double salary) {
        this.salary = salary;
    }

    public Long getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(Long departmentId) {
        this.departmentId = departmentId;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }
}
