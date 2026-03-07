package com.DashBoard;

public class DashBoardFactory {

    public static DashBoard getDashboard(String role) {

        if(role.equalsIgnoreCase("EMPLOYEE")) {

            return new EmployeeDashBoard();

        }
        else if(role.equalsIgnoreCase("MANAGER")) {

            return new ManagerDashBoard();

        }

        return null;
    }

}