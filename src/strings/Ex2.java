package strings;
import java.util.Scanner;

public class Ex2 {
	public static void main(String[] args) {
		
		
		Scanner s=new Scanner(System.in);
		System.out.println("Enter a string:");
		String A=s.next();
		
		System.out.println(A.length());
		String result="";
		
		for (int i=0;i<A.length();i++){
			for(int j=0;j<3;j++){
				result=result.concat(String.valueOf(A.charAt(i)));
			}
		}

		System.out.println(result);
	}

}
