package com.example.managment.controller;

import com.example.managment.entity.Employee;
import com.example.managment.service.EmployeeService;
import org.springframework.web.bind.annotation.*;
import com.example.managment.dto.EmployeeResponseDTO;

import java.util.List;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @GetMapping
    public List<Employee> getAll() {
        return service.getAllEmployees();
    }

    @GetMapping("/{id}")
    public Employee getById(@PathVariable Long id) {
        return service.getEmployee(id);
    }

    @GetMapping("/with-department/{id}")
    public EmployeeResponseDTO getEmployeeWithDepartment(
            @PathVariable Long id) {

        return service.getEmployeeWithDepartment(id);
    }

    @PostMapping
    public Employee create(@RequestBody Employee employee) {
        return service.saveEmployee(employee);
    }

    @PutMapping("/{id}")
    public Employee update(@PathVariable Long id,
                           @RequestBody Employee employee) {

        Employee existing = service.getEmployee(id);

        if (existing == null) {
            return null;
        }

        existing.setName(employee.getName());
        existing.setEmail(employee.getEmail());
        existing.setDepartmentId(employee.getDepartmentId());

        return service.saveEmployee(existing);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.deleteEmployee(id);
        return "Employee deleted successfully";
    }
}