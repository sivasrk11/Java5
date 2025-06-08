package methodOverriding2;


public class Child extends Parent {
	
	
	public void bike() {
		System.out.println("i can't");
	}
	
	public static void main (String [] args) {
		Parent a=new Child();                         // dynamic polymorphism or run time polymorphism
		a.car();
		a.bike();

	}

}
