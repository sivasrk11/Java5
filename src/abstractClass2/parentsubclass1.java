package abstractClass2;

public class parentsubclass1 extends parent {
	
	public void message() {
		System.out.println("this is first subclass");
	}
	
	public static void main (String [] args) {
		parentsubclass1 s1=new parentsubclass1();
		s1.message();
	}

}
