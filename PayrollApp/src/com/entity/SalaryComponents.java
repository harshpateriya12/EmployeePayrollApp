package com.entity;

public class SalaryComponents {
    public double basicSalary, hra, da, allowances, pf, tax, netPay;

    public SalaryComponents(double basicSalary, double hra, double da, double allowances) {
        this.basicSalary = basicSalary;
        this.hra = hra;
        this.da = da;
        this.allowances = allowances;
        // Deductions and net pay are calculated later by the Service
    }
}