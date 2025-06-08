package aaOthers;

public class Greatest {
	public static void main(String[] args) {
		int a=101;int b=10;int c=100;
	       
	       if (a>b && a>c) {
	    	   System.out.println("A is greatest");
	    	   System.out.println("A="+a);
	       }
	       else if (b>a && b>c) {
	    	   System.out.println("B is greatest");
	    	   System.out.println("B="+b);
	       }
	       else if(c>a && c>b) {
	    	   System.out.println("C is greatest");
	    	   System.out.println("C="+c);
	       }
	       
	       else {
	    	   System.out.println("invalid");
	       }
	       
	}

}
