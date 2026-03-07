package com.service;

import java.io.FileWriter;
import java.io.IOException;
import com.entity.PaySlip;

public class FileService {

    public String savePayslipAsText(PaySlip payslip) throws IOException {

        String fileName =
                "Payslip_" + payslip.getEmployee().getEmpId() + "_"
                        + System.currentTimeMillis() + ".txt";

        FileWriter fw = new FileWriter(fileName);
        fw.write(payslip.toString());
        fw.close();

        return fileName;
    }

    public String savePayslipAsPdf(PaySlip payslip) throws IOException {

        String fileName =
                "Payslip_" + payslip.getEmployee().getEmpId() + "_"
                        + System.currentTimeMillis() + ".pdf";

        FileWriter fw = new FileWriter(fileName);
        fw.write(payslip.toString());
        fw.close();

        return fileName;
    }
}