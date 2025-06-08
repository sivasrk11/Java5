package aaOthers;

public class prime5 {
	public static void main(String[] args) {
		
		int n=2;
		System.out.println("your given number is "+n);
		int count=0;
		
		if (n <= 1) {
		      System.out.println("The number is not primeee");
		      return;
		    }
		
		for (int i=2;i<n;i++) {
			if(n%i==0) {
 				count++;
			}
		}
		
		if (count==0) {
			System.out.println("count: "+count);
			System.out.println("The number is prime");          //prime can't divided by other numbers
		}
		
		else {
			System.out.println("count: "+count);
			System.out.println("Not a prime number");
		}
		
		
	}

}
