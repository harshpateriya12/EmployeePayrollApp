package com.DashBoard;

import java.util.ArrayList;

import com.entity.Employee;
import com.entity.PaySlip;

public class ManagerDashBoard implements DashBoard {

    @Override
    public void display(ArrayList<PaySlip> payslips, Employee employee) {

        System.out.println("\n=== MANAGER DASHBOARD ===");

        System.out.println("Manager : " + employee.getName());

        System.out.println("Dashboard Type : " + this.getClass().getName());

        double total = 0;

        for(PaySlip p : payslips) {

            total += p.getComponents().netPay;

        }

        System.out.println("\nTeam Total YTD Earnings : " + total);

    }

}