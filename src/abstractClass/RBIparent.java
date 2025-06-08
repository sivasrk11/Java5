package abstractClass;

abstract public class RBIparent {             // abstract class
	
	static int n=12;                                             // static variable belong to class

	abstract public void getinterest();       // abstract method

	abstract public void css();               // abstract method

	static void check() {                     // normal method
		int c=n;
		System.out.println(c);
	}

	public static void main(String [] args) {
		
		check();
	}
}
