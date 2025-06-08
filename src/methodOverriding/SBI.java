package methodOverriding;

public class SBI extends RBIparent {

	
	SBI(double interestrate) {
		super(interestrate);
	}
	
	//overriding
	public void interest() {
		System.out.println("interest rate of SBI:"+interestrate);
	}
	
	public static void main(String [] args) {
		RBIparent S1=new SBI(5); 
		S1.interest();
		
	}
}
