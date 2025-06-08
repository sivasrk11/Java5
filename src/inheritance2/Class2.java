package inheritance2;

public class Class2 extends Class1 {
	
	public void child() {
		System.out.println("This is child class");	
	}
	public static void main(String [] args) {
		Class2 C1=new Class2(); 
		C1.child();
		C1.parent();
	}
}
