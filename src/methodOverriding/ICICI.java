package methodOverriding;

public class ICICI extends RBIparent {
	
	public ICICI(double interestrate) {
		super(interestrate);
	}
	
	//overriding
	public void interest() {
		System.out.println("Interest rate of ICICI: "+interestrate);
	}

	public static void main(String [] args) {
		RBIparent I1=new ICICI(5.5);
		I1.interest();
	}
}
