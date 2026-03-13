package java_oops;

public class constructor {
    int stdid;
    String stdname;

    // Constructor with parameters
    constructor(int id, String name) {
        stdid = id;
        stdname = name;
    }

    // Default constructor
    constructor() {
        this(101, "Default Student"); // calling parameterized constructor
    }

    void studentDetails() {
        System.out.println("Student Id: " + stdid);
        System.out.println("Student Name: " + stdname);
    }

    public static void main(String[] args) {
    	constructor c1 = new constructor(); // uses default constructor
        c1.studentDetails();

        constructor c2 = new constructor(102, "Alice"); // uses parameterized constructor
        c2.studentDetails();
    }
}