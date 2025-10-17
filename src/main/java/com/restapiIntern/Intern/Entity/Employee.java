package com.restapiIntern.Intern.Entity;

//Employee is a simple model/entity class
public class Employee {

 private final int employee_id;
 private final String first_name;
 private final String last_name;
 private final String email;
 private final String title;

 // Constructor to initialize all fields
 public Employee(int employee_id, String first_name, String last_name, String email, String title) {
     this.employee_id = employee_id;
     this.first_name = first_name;
     this.last_name = last_name;
     this.email = email;
     this.title = title;
 }

 // Getter functions (as required)
 public int getEmployee_id() {
     return employee_id;
 }

 public String getFirst_name() {
     return first_name;
 }

 public String getLast_name() {
     return last_name;
 }

 public String getEmail() {
     return email;
 }

 public String getTitle() {
     return title;
 }
}