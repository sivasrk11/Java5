package aaOthers;

import java.util.Scanner;

public class ReverseTheNumber3 {
	
// reverse the number	
	public static void main (String [] args) {
		
		int a;int c=0;
		
		Scanner s = new Scanner(System.in);
		System.out.println("Enter the number:");
		a = s.nextInt();
		
		while(a>0) {
			int b=a%10;
			c=(c*10)+b;          // important line
			a=a/10;
		}
		System.out.println(c);
	}

}
