 /*   Get the array of value from user  */

package my;
import java.util.Scanner;

public class arrayUserData {
	public static void main(String[]args) {
	
		int i;	
		Scanner s = new Scanner(System.in);
		System.out.println("Enter the number of values to print:");
		int num = s.nextInt();
		int[] arr=new int[num];
		
		for(i=0;i<arr.length;i++) {
			System.out.println("Enter the value for arr["+i+"]");
			arr[i] = s.nextInt();
		}
		
		// print the value using foreach loop
		for(int a:arr) {
			System.out.print(a);
		}
		
		// print the value using for loop
//		for(i=0;i<arr.length;i++) {
//			System.out.println(arr[i]);
//		}
	}
}
