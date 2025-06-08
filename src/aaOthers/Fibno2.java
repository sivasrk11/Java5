package aaOthers;
import java.util.Scanner;

public class Fibno2 {
	public static void main(String[] args) {

		int first=0; int second=1;
		
		for (int i = 1; i <= 10; i++) {
		     System.out.println(first);
		      int next = first + second;
		       first = second;
		      second = next;
		}
		
		
		//int i=1;
//		while (i<=10) {	
//			System.out.println(first);		
//			int next=first+second;
//			first=second;
//			second=next;
//			i++;
//		}
		
		
	}
}



//public static void main(String[] args) {
//    Scanner scanner = new Scanner(System.in);
//
//    // Ask user for the number of terms
//    System.out.print("Enter the number of terms for the Fibonacci series: ");
//    int n = scanner.nextInt();
//
//    // Handle edge cases
//    if (n <= 0) {
//        System.out.println("Please enter a positive integer.");
//    } else {
//        System.out.println("Fibonacci Series up to " + n + " terms:");
//        printFibonacci(n);
//    }
//
//    scanner.close();
//}
//
//// Method to print Fibonacci series
//public static void printFibonacci(int n) {
//    int first = 0, second = 1;
//
//    for (int i = 1; i <= n; i++) {
//        System.out.println(first + " ");
//        int next = first + second;
//        first = second;
//        second = next;
//    }
//}
//}
