package com.example.managment.dto;

import com.example.managment.entity.Employee;

public class EmployeeResponseDTO {

    private Employee employee;
    private DepartmentDTO department;

    public EmployeeResponseDTO() {
    }

    public EmployeeResponseDTO(Employee employee, DepartmentDTO department) {
        this.employee = employee;
        this.department = department;
    }

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    public DepartmentDTO getDepartment() {
        return department;
    }

    public void setDepartment(DepartmentDTO department) {
        this.department = department;
    }
}