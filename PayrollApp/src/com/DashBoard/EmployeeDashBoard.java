package com.DashBoard;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

import com.entity.Employee;
import com.entity.PaySlip;

public class EmployeeDashBoard implements DashBoard {

    @Override
    public void display(ArrayList<PaySlip> payslips, Employee employee) {

        System.out.println("\n=== EMPLOYEE DASHBOARD ===");
        System.out.println("Welcome, " + employee.getName());

        System.out.println("Dashboard Type : " + this.getClass().getName());

        // Sort by Net Pay descending
        Collections.sort(payslips, new Comparator<PaySlip>() {

            public int compare(PaySlip p1, PaySlip p2) {
                return (int)(p2.getComponents().netPay - p1.getComponents().netPay);
            }

        });

        System.out.println("\nRecent Payslips (Top 3):");

        int count = 0;

        for(PaySlip p : payslips) {

            System.out.println(p.getMonth() + " : " + p.getComponents().netPay);

            count++;

            if(count == 3)
                break;
        }

        double total = 0;

        for(PaySlip p : payslips) {
            total += p.getComponents().netPay;
        }

        System.out.println("\nYear-To-Date Earnings : " + total);

    }

}