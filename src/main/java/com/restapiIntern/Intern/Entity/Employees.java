package com.restapiIntern.Intern.Entity;


import java.util.ArrayList;
import java.util.List;

// Employees is a container/wrapper class for the list of employees
public class Employees {

    private List<Employee> employeeList;

    public Employees() {
        this.employeeList = new ArrayList<>();
    }

    // Getter function (as required)
    public List<Employee> getEmployeeList() {
        return employeeList;
    }

    // Setter function (as required)
    public void setEmployeeList(List<Employee> employeeList) {
        this.employeeList = employeeList;
    }
}