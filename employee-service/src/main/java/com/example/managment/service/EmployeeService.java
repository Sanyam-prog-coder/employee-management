package com.example.managment.service;

import com.example.managment.client.DepartmentClient;
import com.example.managment.dto.DepartmentDTO;
import com.example.managment.dto.EmployeeResponseDTO;
import com.example.managment.entity.Employee;
import com.example.managment.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository repository;
    private final DepartmentClient departmentClient;

    public EmployeeService(EmployeeRepository repository,
                           DepartmentClient departmentClient) {
        this.repository = repository;
        this.departmentClient = departmentClient;
    }

    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    public Employee getEmployee(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Employee saveEmployee(Employee employee) {

        if(repository.existsByEmail(employee.getEmail())) {
            throw new RuntimeException("Email already exists");
        }
        return repository.save(employee);
    }

    public void deleteEmployee(Long id) {
        repository.deleteById(id);
    }

    public EmployeeResponseDTO getEmployeeWithDepartment(Long id) {

        Employee employee = repository.findById(id).orElse(null);

        if (employee == null) {
            return null;
        }

        DepartmentDTO department =
                departmentClient.getDepartmentById(employee.getDepartmentId());

        return new EmployeeResponseDTO(employee, department);
    }
}