/* Find the sum of all input numbers   */

package BreakAndContAndSwith;
import java.util.Scanner;

public class Break2 {
	public static void main(String[] args) {
		double n,sum=0.0;
		Scanner scanner = new Scanner(System.in);
		System.out.println("enter the number:");
		
//	     n = scanner.nextInt();
//	     System.out.println(n);
		
		while(true) {
			n= scanner.nextDouble();
			if(n<0.0) {
				break;
			}
			sum=sum+n;
		}
	     
		System.out.println(sum);   
	     
	}

}
