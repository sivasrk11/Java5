/* For a given n, find the nearest number divisible by 10 that is less than or equal to n*/

package BreakAndContAndSwith;
import java.util.Scanner;

public class Break {
	public static void main(String[] args) {
		
		int n;
		Scanner scanner = new Scanner(System.in);
		 System.out.println("Enter the number:");
		 n= scanner.nextInt();

		 
		 while (true) {
			 if (n%10==0) {
				 System.out.println(n);
				 break;
			 }
			 n--;
		 }
		
	}

}