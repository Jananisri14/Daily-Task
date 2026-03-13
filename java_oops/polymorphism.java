package java_oops;
//method overloading: 
public class polymorphism {
	static int add(int a,int b) {
		return a+b;
	}
	static double add(double a,double b) {
		return a+b;
	}

	public static void main(String[] args) {
		polymorphism p1=new polymorphism();
		System.out.println(p1.add(2, 5));
		System.out.println(p1.add(2.34, 6.14));

	}

}
