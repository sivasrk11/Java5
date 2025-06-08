package aaOthers;

import java.util.Scanner;

public class Palindrome4 {
	public static void main(String[] args) {
		
		int a;int r=0;int c=0;int check;
		
		Scanner s = new Scanner(System.in);
		System.out.println("Enter the number:");
		a = s.nextInt();
		
		check=a;
		
		while(a>0) {
			r=a%10;
			c=(c*10)+r;
			a=a/10;
		}
		System.out.println("final:"+c);
		
		if (c==check) 
			System.out.println("palindrome number");
		else
			System.out.println("not palindrome");
	}
	
}
