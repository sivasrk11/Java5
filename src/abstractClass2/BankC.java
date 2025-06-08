package abstractClass2;

public class BankC extends bank {
	
	public void getBalance() {
		System.out.println("$200 is deposited");
	}
	public static void main(String [] args) {
		BankC b=new BankC();
		b.getBalance();
	}

}
