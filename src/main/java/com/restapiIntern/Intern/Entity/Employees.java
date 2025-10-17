package com.restapiIntern.Intern.Entity;


import java.util.ArrayList;
import java.util.List;

public class Employees {

    private List<Employee> employeeList;

    public Employees() {
        this.employeeList = new ArrayList<>();
    }

    // Getter function
    public List<Employee> getEmployeeList() {
        return employeeList;
    }

    // Setter function
    public void setEmployeeList(List<Employee> employeeList) {
        this.employeeList = employeeList;
    }
}