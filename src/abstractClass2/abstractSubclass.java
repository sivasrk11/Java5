package abstractClass2;

public class abstractSubclass extends abstractsource {
	
	public void a_method() {
		System.out.println("This is abstract method");
	}
	
	public void non() {
		System.out.println("this is normal method");
	}
	public static void main (String [] args) {
		abstractSubclass s=new abstractSubclass();
		s.a_method();
		s.non();
	}

}
