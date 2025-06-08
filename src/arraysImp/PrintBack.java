package arraysImp;

import java.util.Arrays;

public class PrintBack {

	public static void main(String[] args) {
		int [] arr= {1,2,3,4,5};
		
		//print backward
		for(int i=arr.length-1;i>=0;i--) {
			System.out.print(arr[i]+" ");
		}
		
		System.out.println("");
		
		
		// print ascending order
		Arrays.sort(arr);

		for(int a:arr) {
			System.out.print(a+" ");
		}
	}

}
