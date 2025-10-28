package com.example.coursework1.service;

import com.example.coursework1.entity.Employee;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class DepartmentService {

    private final EmployeeService employeeService;

    public DepartmentService(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    public Employee findMaxSalaryEmployeeInDepartment(int departmentId) {
        return employeeService.getAllEmployees().stream()
                .filter(emp -> emp.getDepartment() == departmentId)
                .max(Comparator.comparingInt(Employee::getSalary))
                .orElse(null);
    }

    public Employee findMinSalaryEmployeeInDepartment(int departmentId) {
        return employeeService.getAllEmployees().stream()
                .filter(emp -> emp.getDepartment() == departmentId)
                .min(Comparator.comparingInt(Employee::getSalary))
                .orElse(null);
    }

    public List<Employee> getAllEmployeesInDepartment(int departmentId) {
        return employeeService.getAllEmployees().stream()
                .filter(emp -> emp.getDepartment() == departmentId)
                .collect(Collectors.toList());
    }

    public Map<Integer, List<Employee>> getAllEmployeesGroupedByDepartment() {
        return employeeService.getAllEmployees().stream()
                .collect(Collectors.groupingBy(Employee::getDepartment));
    }
}
