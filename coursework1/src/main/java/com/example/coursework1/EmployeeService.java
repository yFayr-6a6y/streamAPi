package com.example.coursework1.service;

import com.example.coursework1.entity.Employee;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
public class EmployeeService {

    private final List<Employee> employees = Arrays.asList(
            new Employee("Petrov Ivan Alexeyevich", 1, 50000),
            new Employee("Smirnova Maria Ivanovna", 2, 65000),
            new Employee("Ivanov Dmitry Vladimirovich", 3, 63000),
            new Employee("Kuznetsova Ekaterina Sergeevna", 4, 1000),
            new Employee("Volkov Alexey Mikhailovich", 5, 28000),
            new Employee("Morozova Olga Nikolaevna", 3, 32000),
            new Employee("Sidorov Pavel Andreevich", 2, 56000),
            new Employee("Popova Anna Dmitrievna", 4, 46000),
            new Employee("Romanov Sergey Igorevich", 5, 54300),
            new Employee("Orlova Natalia Viktorovna", 5, 90000)
    );

    public List<Employee> getAllEmployees() {
        return employees;
    }
}

