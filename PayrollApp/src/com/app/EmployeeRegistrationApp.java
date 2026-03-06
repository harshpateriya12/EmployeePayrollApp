package com.app;

import com.entity.*;
import com.service.Validator;
import com.auth.*;
import com.exception.ValidationException;
import java.util.Scanner;

public class EmployeeRegistrationApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AuthenticationService authService = new AuthenticationService();

       
        try {
            System.out.print("Enter Employee ID (EMP-XXXX): ");
            String id = sc.nextLine();
            Validator.validateEmpId(id);

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Create Username: ");
            String uname = sc.nextLine();
            System.out.print("Create Password: ");
            String pass = sc.nextLine();

            // Creating Objects
            RegularEmployee newUser = new RegularEmployee(uname, pass);
            Employee emp = new Employee(id, name, newUser);
            
            // Saving to Database
            authService.registerNewUser(newUser);
            System.out.println("Registration Complete for: " + emp);

           
            System.out.print("Enter Username to Login: ");
            String loginUname = sc.nextLine();
            System.out.print("Enter Password: ");
            String loginPass = sc.nextLine();

            Session session = authService.login(loginUname, loginPass);

            if (session != null) {
                System.out.println("Accessing Dashboard...");
                System.out.println("Welcome, " + loginUname );
            } else {
                System.out.println("Login Failed. Invalid credentials.");
            }

        } catch (ValidationException e) {
            System.out.println("Validation Error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}