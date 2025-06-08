package methodOverriding;

public class KVB extends RBIparent {
	
	KVB(double interestrate) {
		super(interestrate);
	}
	
	//overriding
	public void interest() {
		System.out.println("Interest rate of KVB is: "+interestrate);
	}
	
	public static void main(String [] args) {
		RBIparent K1=new KVB(4);
		K1.interest()  ;
	}

}
