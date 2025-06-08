package abstractClass2;

public class parentsubclass2 extends parent {
	
	public void message() {
		System.out.println("This is second subclass");
	}
	public static void main(String [] args) {
		parentsubclass2 s1=new parentsubclass2();
		s1.message();
	}

}
