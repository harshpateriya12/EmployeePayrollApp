package com.app;

import com.entity.*;
import com.service.*;
import com.auth.*;
import com.exception.ValidationException;
import java.util.Scanner;

public class EmployeeRegistrationApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AuthenticationService authService = new AuthenticationService();
        PayrollService payrollService = new PayrollService();

        try {
            //REGISTRATION
            
            System.out.print("Enter ID (EMP-XXXX): ");
            String id = sc.nextLine();
            Validator.validateEmpId(id);
            System.out.print("Enter Name: ");
            String name = sc.nextLine();
            System.out.print("Set Password: ");
            String pass = sc.nextLine();

            RegularEmployee userAcc = new RegularEmployee(name, pass);
            Employee emp = new Employee(id, name, userAcc);
            authService.registerNewUser(userAcc);

            // LOGIN
            System.out.println("LOGIN");
            System.out.print("Username: ");
            String u = sc.nextLine();
            System.out.print("Password: ");
            String p = sc.nextLine();

            Session session = authService.login(u, p);
            if (session == null) return;

            // USE CASE 3: PAYSLIP GENERATION 
            System.out.println("PAYSLIP GENERATION");
            System.out.print("Enter Month (e.g., March 2026): ");
            String month = sc.nextLine();
            System.out.print("Basic Salary: ");
            double basic = sc.nextDouble();
            System.out.print("HRA: ");
            double hra = sc.nextDouble();
            System.out.print("DA: ");
            double da = sc.nextDouble();
            System.out.print("Allowances: ");
            double allow = sc.nextDouble();

            PaySlip payslip = payrollService.generatePayslip(emp, month, basic, hra, da, allow);
            System.out.println(payslip);

        } catch (ValidationException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}