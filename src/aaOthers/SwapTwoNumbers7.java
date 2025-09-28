package aaOthers;

public class SwapTwoNumbers7 {
	
	int a=10;
	int b=20;
	int c;
	
	public void withThird() {
		// swap two number with using 3rd variable
		
		System.out.println("Before swapping:  a="+a+"  "+"b="+b);
		c=a;
		a=b;
		b=c;
		System.out.println("After swapping:  a="+a+"  "+"b="+b);
	}
	
	public void withoutThird() {
		// swap two number without using 3rd variable
		System.out.println("Before swapping:  a="+a+"  "+"b="+b);
		 a=a-b;
		 b=a+b;
		 a=b-a;
		 System.out.println("After swapping:  a="+a+"  "+"b="+b);
	}
	
	public static void main (String [] args) {
		SwapTwoNumbers7 A=new SwapTwoNumbers7();
		A.withThird();
		System.out.println("");
		A.withoutThird();
	}

}
