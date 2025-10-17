package com.restapiIntern.Intern.Service;


import com.restapiIntern.Intern.Entity.Employee;
import com.restapiIntern.Intern.Entity.Employees;
import org.springframework.stereotype.Service;
import jakarta.annotation.PostConstruct; // Use jakarta for Spring Boot 3+

import java.util.ArrayList;
import java.util.List;

@Service
public class EmployeeService {

    private Employees employees;

    @PostConstruct
    public void initializeEmployees() {
        this.employees = new Employees();
        List<Employee> list = new ArrayList<>();
        
        // Hard-coded example employees (Initial Data)
        list.add(new Employee(101, "Alice", "Johnson", "alice.j@corp.com", "Software Engineer"));
        list.add(new Employee(102, "Bob", "Smith", "bob.s@corp.com", "Product Manager"));
        list.add(new Employee(103, "Charlie", "Brown", "charlie.b@corp.com", "Data Analyst"));
        list.add(new Employee(104, "Diana", "Prince", "diana.p@corp.com", "UX Designer"));

        this.employees.setEmployeeList(list);
    }

    // Supports the GET request
    public Employees getAllEmployees() {
        return employees;
    }

    // Supports the POST request (Task 3: Implement Upload)
    public Employee addEmployee(Employee employee) {
        // Add the new employee to the central list
        this.employees.getEmployeeList().add(employee);
        return employee; 
    }
}