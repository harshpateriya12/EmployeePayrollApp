package com.service;

import com.entity.*;

public class PayrollService {
    public PaySlip generatePayslip(Employee employee, String month, double basic, double hra, double da, double allowances) {
        SalaryComponents sc = new SalaryComponents(basic, hra, da, allowances);

        // Calculation Logic
        double gross = basic + hra + da + allowances;
        sc.pf = basic * 0.12;  // 12% PF
        sc.tax = gross * 0.10; // 10% Tax
        sc.netPay = gross - (sc.pf + sc.tax);

        return new PaySlip(employee, sc, month);
    }
}