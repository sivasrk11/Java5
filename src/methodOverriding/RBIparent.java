package methodOverriding;

public class RBIparent {
	double interestrate;
	
	RBIparent(double interestrate) {
		this.interestrate=interestrate;
	}
	//override
	public void interest() {
		System.out.println("RBI interest rate banks:"+interestrate);
	}
	

	public static void main(String [] args) {
		RBIparent R1=new RBIparent(7);
		R1.interest();
	}
}
