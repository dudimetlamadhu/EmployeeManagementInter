package com.restapiIntern.Intern.Controller;


import com.restapiIntern.Intern.Entity.Employee;
import com.restapiIntern.Intern.Entity.Employees;
import com.restapiIntern.Intern.Service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    // Existing: Handles HTTP GET request at http://localhost:8080/employees
    @GetMapping("/employees")
    public Employees getAllEmployees() {
        return employeeService.getAllEmployees();
    }

    // NEW: Handles HTTP POST request at http://localhost:8080/employees (Step 3)
    @PostMapping("/employees")
    public Employee addEmployee(@RequestBody Employee newEmployee) {
        // @RequestBody converts the incoming JSON payload into an Employee object
        return employeeService.addEmployee(newEmployee);
    }
}