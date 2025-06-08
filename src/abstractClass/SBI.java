package abstractClass;

public class SBI extends RBIparent {

	//Override
	public void getinterest() {
		System.out.println("5.5 is interest rate of SBI");
	}

   //Override
	public void css() {
		System.out.println("3.5 is CSS");

	}
	public static void main(String [] args) {
		RBIparent s=new SBI();	   // parent class reference, child class object	
		s.getinterest();
		s.css();
		
		check();
	}

}
