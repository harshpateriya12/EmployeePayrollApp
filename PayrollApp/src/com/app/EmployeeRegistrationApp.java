package com.app;

import com.entity.*;
import com.service.Validator;
import com.exception.ValidationException;
import java.util.Scanner;
import java.io.IOException;

public class EmployeeRegistrationApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("USE CASE 1: EMPLOYEE REGISTRATION ");

        try {
            System.out.print("Enter Employee ID (EMP-XXXX): ");
            String id = sc.nextLine();
            Validator.validateEmpId(id);

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Email: ");
            String email = sc.nextLine();
            Validator.validateEmail(email);

            System.out.print("Enter Phone (10 digits): ");
            String phone = sc.nextLine();
            Validator.validatePhone(phone);

            System.out.print("Create Username: ");
            String user = sc.nextLine();
            System.out.print("Create Password: ");
            String pass = sc.nextLine();

            // Object Created
            UserAccount account = new UserAccount(user, pass);
            Employee emp = new Employee(id, name, email, phone, account);

            
            emp.persist();

            System.out.println("\nEmployee Registered Successfully:");
            System.out.println(emp);
            System.out.println("\nData persisted in file: employee_data.txt");

        } catch (ValidationException e) {
            System.err.println("\nValidation Failed: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("\nError saving employee data!");
        } finally {
           
        }
    }
}