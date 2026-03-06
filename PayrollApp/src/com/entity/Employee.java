package com.entity;

import java.io.FileWriter;
import java.io.IOException;

public class Employee {
    private String empId;
    private String name;
    private String email;
    private String phone;
    private UserAccount account; 

    public Employee(String empId, String name, String email, String phone, UserAccount account) {
        this.empId = empId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.account = account;
    }

    public void persist() throws IOException {
        try (FileWriter writer = new FileWriter("employee_data.txt", true)) {
            writer.write(this.toString() + "\n-----------\n");
        }
    }

    @Override
    public String toString() {
        return "Employee ID : " + empId + 
               "\nName        : " + name + 
               "\nEmail       : " + email + 
               "\nPhone       : " + phone + 
               "\n" + account.toString();
    }
}