package my2;
import java.util.*; 

class DisplayDay   
{  
	public static void main(String[] args)  
	{  
		Scanner s= new Scanner(System.in);      
		System.out.print("Enter first number- ");  
		int a= s.nextInt();  
		System.out.print("Enter second number- ");  
		int b= s.nextInt();  
		System.out.print("Enter third number- ");  
		int c= s.nextInt();  
		int d=a+b+c;  
		System.out.println("Total= " +d);  
	}  
}  