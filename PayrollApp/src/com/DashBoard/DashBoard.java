package com.DashBoard;

import java.util.ArrayList;
import com.entity.Employee;
import com.entity.PaySlip;

public interface DashBoard {

    void display(ArrayList<PaySlip> payslips, Employee employee);

}