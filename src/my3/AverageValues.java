/*  Get the data from the user to do average        */

package my3;
import java.util.Scanner;

public class AverageValues {
	public static void main(String[] args) {
		int tot=0;int avg=0;
		
		Scanner s = new Scanner(System.in);
		System.out.println("enter the number of values to average:");
		int a = s.nextInt();
		
		for (int i=1; i<=a;i++)
		{
			System.out.println("enter the val:");
			int val = s.nextInt();
			tot= val + tot;	
		}
		    System.out.println("sum of values= "+tot);
			avg=tot/a;
			System.out.println("Average of values= "+avg);			
	}

}
