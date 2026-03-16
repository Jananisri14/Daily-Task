package java_oops;

import java.util.Scanner;

public class EmployeePayroll {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Employee details
        System.out.print("Enter Employee ID: ");
        int empId = sc.nextInt();

        System.out.print("Enter Employee Name: ");
        String empName = sc.next();

        System.out.print("Enter Basic Salary: ");
        double basicSalary = sc.nextDouble();

        // Salary calculations
        double hra = basicSalary * 0.20;   // 20% HRA
        double da = basicSalary * 0.10;    // 10% DA
        double grossSalary = basicSalary + hra + da;

        double tax = grossSalary * 0.05;   // 5% tax
        double netSalary = grossSalary - tax;

        // Display payroll details
        System.out.println("\n------ Employee Payroll ------");
        System.out.println("Employee ID: " + empId);
        System.out.println("Employee Name: " + empName);
        System.out.println("Basic Salary: " + basicSalary);
        System.out.println("HRA: " + hra);
        System.out.println("DA: " + da);
        System.out.println("Gross Salary: " + grossSalary);
        System.out.println("Tax Deduction: " + tax);
        System.out.println("Net Salary: " + netSalary);

        sc.close();
    }
}
