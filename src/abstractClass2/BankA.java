package abstractClass2;

public class BankA extends bank {
	
	public void getBalance() {
		System.out.println("$100 deposited");
	}
	public static void main(String [] args) {
		BankA b=new BankA();
		b.getBalance();
	}

}
