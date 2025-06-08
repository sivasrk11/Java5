package encapsulation;

public class Class2 {

	public static void main(String[]args) {
		Class1 C=new Class1(20,"ram");
		System.out.println(C.getmark());
		
		C.setmark(100);
		System.out.println(C.getmark());
	}
}
