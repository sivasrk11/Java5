package samples;

import java.util.Scanner;

public class SumOfNaturalNo {

	public static void main(String[] args) {
		int sum=0;int a = 0;
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the value:");
		a = s.nextInt();
		
		for(int i=1;i<=a;i++) {
			sum+=i;  // sum = sum + i;
		}
        System.out.println("Total: "+sum);
	}

}
