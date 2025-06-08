/* Last digit checker  */

package my2;
import java.util.Scanner;

public class LastDigitChecker {
	public static void main(String[] args) {

		int a; int b; int c;
		Scanner s = new Scanner(System.in);
		System.out.println("enter the number A:");
		a = s.nextInt();
		System.out.println("enter the number B:");
		b = s.nextInt();
		System.out.println("enter the number C:");
		c = s.nextInt();

		if( a < 10 || a > 1000 || b < 10 || b > 1000 || c < 10 || c > 1000){
			System.out.println("Invalid number");
		}
		else {
			a %= 10;b%=10;c%=10;

			if (a==b && a==c && b==c ) {
				System.out.println("true");
			}
			else {
				System.out.println("false");
			}
		}
	}

}
