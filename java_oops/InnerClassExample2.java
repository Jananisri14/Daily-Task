//Illustration of Static Nested Classes
package java_oops;
class Person1{
	int age =20;
	static int weight=49;
	static class gender{
		void nonStaticDisplay() {
			System.out.println("In non Static Display Method");
			System.out.println("Weight Value"+weight);
		}
		static void staticDisplay() {
			System.out.println("In static Display Method");
			System.out.println("Weight value"+weight);
		}
		
	}
	gender g=new gender();
}
public class InnerClassExample2 {

	public static void main(String[] args) {
		Person1 p1=new Person1();
		p1.g.nonStaticDisplay();
		Person1.gender.staticDisplay(); 
		
		
	
	}

}
