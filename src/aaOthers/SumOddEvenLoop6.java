/* write a program to display sum of odd and even numbers that full b/w 1 to 30   */

package aaOthers;

public class SumOddEvenLoop6 {
	public static void main(String [] args) {
		
		int n=31,evencount=0,oddcount=0;

		for (int i=1;i<n;i++) {
			if (i%2==0) {
				evencount++;								
			}

		}
		System.out.println("No of even numbers: "+evencount);

		for (int i=1;i<n;i++) {
			if (i%2!=0) {
				oddcount++;							
			}
		}
		System.out.println("No of odd numbers: "+oddcount);		
	}		
}

