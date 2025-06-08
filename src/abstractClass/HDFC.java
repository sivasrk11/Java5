package abstractClass;

public class HDFC extends RBIparent {
	
	//override
	public void getinterest() {
		System.out.println("5.7 is interest rate of HDFC");
	}

	//Override
	public void css() {
		System.out.println("4 is CSS");

	}
	public static void main(String [] args) {
		RBIparent s=new HDFC();		// parent class reference, child class object
		s.getinterest();
		//s.css();
	}
}

