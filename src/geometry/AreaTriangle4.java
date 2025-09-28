/* Write a program to print the area and perimeter of a triangle having sides of 3, 4 and 5 units
by creating a class named 'Triangle' without any parameter in its constructor  */

package geometry;
import java.util.Scanner;

public class AreaTriangle4 {
	
static int[] tri () {
		
		Scanner s = new Scanner(System.in);
		System.out.println("Enter the value of A :");
		int a = s.nextInt();
		System.out.println("Enter the value of Base :");
		int base = s.nextInt();
		System.out.println("Enter the value of C :");
		int c = s.nextInt();
		System.out.println("Enter the Height :");
		int height=s.nextInt();
		
		int d=a+base+c;
		int area=(base*height)/2;
		return new int[] {d, area};    // return two in values[d and area]
			
	}
	
public static void main(String [] args) {
	int result[] = tri();
	System.out.println("perimeter: "+result[0]);
	System.out.println("area: "+result[1]);
	
}
}
