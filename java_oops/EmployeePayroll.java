packagepackage java_oops;

public class EmployeePayroll {

    public static void main(String[] args) {

        int empId = Integer.parseInt(args[0]);
        String empName = args[1];
        double basicSalary = Double.parseDouble(args[2]);

        double hra = basicSalary * 0.20;
        double da = basicSalary * 0.10;
        double grossSalary = basicSalary + hra + da;
        double tax = grossSalary * 0.05;
        double netSalary = grossSalary - tax;

        System.out.println("----- Employee Payroll -----");
        System.out.println("Employee ID: " + empId);
        System.out.println("Employee Name: " + empName);
        System.out.println("Basic Salary: " + basicSalary);
        System.out.println("Gross Salary: " + grossSalary);
        System.out.println("Net Salary: " + netSalary);
    }
}
