package java_oops;
//method overloading:
class Poly1 {
	void run() {
		System.out.println("Vehicle is running");
	}
}
	class poly3 extends Poly1{
		void run() {

			System.out.println("car is running");
		}
	}
	
public class Poly2{
	public static void main(String[] args) {
		Poly1 obj1=new Poly1();
		obj1.run();
		Poly1 obj2=new poly3();
		obj2.run();
		
		

	}

}
