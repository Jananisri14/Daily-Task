//Illustration of Method local Inner Class
package java_oops;
class Outer{
	int value=10;
	public void outerClassMethod() {
		System.out.println("Inside the method of outer class");
		class inner{
			public void innerClassMethod() {
				System.out.println("Inside the method of inner class");
				System.out.println("Value="+value);
		}
	}
		inner i1=new inner();
		i1.innerClassMethod();
	}
}
public class InnerClassExample3 {

	public static void main(String[] args) {
		Outer o1=new Outer();
		o1.outerClassMethod();

	}

}
