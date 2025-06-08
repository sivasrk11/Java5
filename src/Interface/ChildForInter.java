package Interface;

public class ChildForInter implements ParentInterface,Interface2 {   // multiple inheritance using interface 
	
	
	public void savingsInterestRate() {
		System.out.println("4%");
	}
	
    public void CSRinterestRate() {
    	System.out.println("15%");
	}
	
	public void fixedDepositInterestRate() {
    	System.out.println("10%");
	}

	public static void main(String[] args) {
		ChildForInter A=new ChildForInter();
		A.CSRinterestRate();
		A.savingsInterestRate();
		A.fixedDepositInterestRate();
 
	}

}
