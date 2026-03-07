package com.entity;

public class PaySlip {
    private Employee employee; // Aggregation
    private SalaryComponents components; // Composition
    private String month;

    public PaySlip(Employee employee, SalaryComponents components, String month) {
        this.employee = employee;
        this.components = components;
        this.month = month;
    }

    @Override
    public String toString() {
        return "\nPAYSLIP\n" +
               "Month        : " + month + "\n" +
               "Employee ID  : " + employee.getEmpId() + "\n" +
               "Employee Name: " + employee.getName() + "\n" +
               "Earnings\n" +
               "Basic Salary : " + components.basicSalary + "\n" +
               "HRA          : " + components.hra + "\n" +
               "DA           : " + components.da + "\n" +
               "Allowances   : " + components.allowances + "\n" +
               "Deductions\n" +
               "PF           : " + components.pf + "\n" +
               "Tax          : " + components.tax + "\n" +
               "Net Pay      : " + components.netPay + "\n";
               
    }
}