package com.example.coursework1.controller;

import com.example.coursework1.entity.Employee;
import com.example.coursework1.service.DepartmentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/departments")
public class DepartmentController {

    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @GetMapping("/max-salary")
    public Employee getMaxSalaryEmployee(@RequestParam int departmentId) {
        return departmentService.findMaxSalaryEmployeeInDepartment(departmentId);
    }

    @GetMapping("/min-salary")
    public Employee getMinSalaryEmployee(@RequestParam int departmentId) {
        return departmentService.findMinSalaryEmployeeInDepartment(departmentId);
    }

    @GetMapping("/all")
    public Object getAllEmployees(@RequestParam(required = false) Integer departmentId) {
        if (departmentId != null) {
            return departmentService.getAllEmployeesInDepartment(departmentId);
        } else {
            return departmentService.getAllEmployeesGroupedByDepartment();
        }
    }
}
