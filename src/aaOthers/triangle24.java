/* program to check whether it is an equilateral, isosceles or scalene triangle       */

package aaOthers;
import java.util.Scanner;

public class triangle24 {
	public static void main(String[] args) {
		int a;int b; int c;
		
		Scanner s = new Scanner(System.in);
		System.out.println("enter the number A:");
		a = s.nextInt();
		System.out.println("enter the number B:");
		b = s.nextInt();
		System.out.println("enter the number C:");
		c = s.nextInt();
		
		if (a==b && b==c) {
			System.out.println("Equilateral Triangle");
		}
		else if (a==b || a==c || b==c) {
			System.out.println("Isosceles Triangle");
		}
		else {
			System.out.println("Scalene Triangle");
		}
	}

}
