package java_oops;
import java.util.*;
public class oops1 {
	int empid;
	String empname;
	void setEmployee(int empid,String empname) {
		this.empid=empid;
		this.empname=empname;
	}
	void getEmployee() {
		System.out.println("The employee ID :"+empid);
		System.out.println("The employee Name :"+empname);
		}
	public static void main(String[]args) {
				oops1 E1=new oops1();//First Object creation
				oops1 E2=new oops1();//Second Object creation
				E1.setEmployee(1001, "Ram");
				E2.setEmployee(1002, "sita");
				E1.getEmployee();
				E2.getEmployee();	
			}
		
	}


