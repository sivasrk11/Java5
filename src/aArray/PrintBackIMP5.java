package aArray;

import java.util.Arrays;
import java.util.Collections;

public class PrintBackIMP5 {
	public static void main(String[] args) {
		int [] arr= {1,10,3,9,4,5};

		//print backward
		System.out.print("Array in reverse order: ");
		for(int i=arr.length-1;i>=0;i--) {
			System.out.print(arr[i]+" ");
		}
		System.out.println(""); 
		System.out.println("");

		for(int a:arr) {
			System.out.print(a+" ");
		}	
		System.out.println("");

		//print ascending order
		Arrays.sort(arr);

		for(int a:arr) {
			System.out.print(a+" ");
		}
		System.out.println("");
		System.out.println("toString");
		
		System.out.println(Arrays.toString(arr));          // Print array in readable format

		// sort descending order
		Integer [] arr1= {1,20,3,40,5,0};
		Arrays.sort(arr1,Collections.reverseOrder());

		System.out.println(Arrays.toString(arr1));

		//		for(Integer a:arr1) {
		//			System.out.print(a+" ");
		//		}

		// sort the string
		String [] arr2= {"z","c","b","a","s"};
		Arrays.sort(arr2);
		System.out.println(Arrays.toString(arr2));
	}
}
