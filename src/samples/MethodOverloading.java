// method overloading
package samples;

public class MethodOverloading {
	
	static void method(int a) {
		System.out.println(a);
	}
	
	static void method(int a,int b) {
		System.out.println(a+b);
	}
	
	static void method(int a,int b,int c) {
		System.out.println(a+b+c);
	}
	
	public static void main(String args[]) {
		method(3);
		method(5,5);
		method(5,10,5);
	}

}
