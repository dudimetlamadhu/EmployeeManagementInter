package com.restapiIntern.Intern.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.restapiIntern.Intern.Entity.Employees;
import com.restapiIntern.Intern.Service.EmployeeService;

@RestController // Marks this as the web/presentation layer
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService; // Use the Service class

    // Handles HTTP GET request at http://localhost:8080/employees (Step 6)
    @GetMapping("/employees")
    public Employees getAllEmployees() {
        // Delegate the business logic (data retrieval) to the Service layer
        return employeeService.getAllEmployees();
    }
}