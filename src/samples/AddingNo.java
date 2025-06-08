package samples;
import java.util.Scanner;

public class AddingNo {
	public static void main(String[] args) {
		int a;int sum=0;
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the number:");
		a = scanner.nextInt();
		
		while(a>0) {
			int b=a%10;	
			sum=sum+b;
			a =a/10;
		}
		System.out.println(sum);
	}

}
