package com.entity;

public class Employee {
    private String empId;
    private String name;
    private RegularEmployee userAccount; // Composition: Employee HAS-A User

    public Employee(String empId, String name, RegularEmployee userAccount) {
        this.empId = empId;
        this.name = name;
        this.userAccount = userAccount;
    }

    @Override
    public String toString() {
        return "ID: " + empId + " | Name: " + name + " | Role: " + userAccount.getRole();
    }
}