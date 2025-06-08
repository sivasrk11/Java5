package my;
import java.util.Scanner;


public class methodsPrimeNo {
	
		public static void method1() {
			int n;int count=0;
			
			Scanner s = new Scanner(System.in);
			System.out.println("Enter the number:");
			n = s.nextInt();
			
			for (int i=2;i<n;i++) {
				if(n%i==0) {	
	 				count++;
				}
			}
			System.out.println("count: "+count);
			
			if (count==0) {		
				System.out.println("The number is prime");
			}
			
			else {
				System.out.println("Not a prime number");
			}
		}
			
			public static void main(String [] args) {
//				methodsPrimeNo A1=new methodsPrimeNo();
//				A1.method1();
				method1();
			}
		
}
