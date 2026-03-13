package java_oops;

import java.util.*;
class ThisKey {
    int empid;
    String empname;
    double empsalary;

    // Constructor using "this"
    ThisKey(int empid, String empname, double empsalary) {
        this.empid = empid;
        this.empname = empname;
        this.empsalary = empsalary;
        System.out.println("Employee record created successfully");
    }

    // Default constructor calling parameterized constructor
    ThisKey() {
        this(101, "default employee", 30000);
        System.out.println();
    }

    // Using "this" to call another method
    void RegEmployee() {
        System.out.println("Registering employee...");
        this.displayDetails();
    }

    void displayDetails() {
        System.out.println("Employee Id: " + empid);
        System.out.println("Employee Name: " + empname);
        System.out.println("Employee Salary: " + empsalary);
        System.out.println();
    }

    // Using "this" to pass current object
    void sendForProcessing() {
        Depart hr = new Depart();
        hr.processEmployee(this); // pass current object
    }

    ThisKey updateSalary(double hikePercentage) {
        this.empsalary = empsalary + (empsalary * hikePercentage / 100);
        return this;
    }

    // Inner class for Department
    class Depart {
        void processEmployee(ThisKey t) {
            System.out.println("HR Department Processing Employee...");
            System.out.println("Processed Employee " + t.empname + " with salary " + t.empsalary);
            System.out.println();
        }
    }
}

// Separate class with main method
public class ThisKeyExample {
    public static void main(String[] args) {
        ThisKey emp = new ThisKey();
        emp.RegEmployee();
        emp.sendForProcessing();
        emp.updateSalary(10);
        emp.displayDetails();

        ThisKey emp1 = new ThisKey(102, "John Doe", 40000);
        emp1.RegEmployee();
        emp1.sendForProcessing();
        emp1.updateSalary(15);
        emp1.displayDetails();
    }
}