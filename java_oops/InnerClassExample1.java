//Illustration of Regular Inner class
package java_oops;
class oc{ //outer class
	int age=18;
	public void checkAge() {
		System.out.println("In CheckAge() Method call");
	}
	class innerClass{      //inner class
		public void show() {
			System.out.println("In show() Method call");
		}
	}
}
public class InnerClassExample1{
	public static void main(String[] args) {
		oc o1=new oc();        //object creation for outer class
		o1.checkAge();    //method call for outer class
		oc.innerClass i1=o1.new innerClass(); //object creation for inner class
		i1.show();   //method call for inner class
		

	}
}