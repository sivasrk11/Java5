package aaString;


public class ReverseTheString1 {
	
	// without inbuilt function
	public void without() {
		String a="this is the way";
		String rev="";
		
		for(int i=0;i<a.length();i++) {
			rev=a.charAt(i)+rev;
		}
		System.out.println("Without inbuilt function: "+rev);
	}
	
	
	public static void main (String [] args) {
		ReverseTheString1 A =new ReverseTheString1();
		A.without();
		
		// inbuilt functions
		
		StringBuffer a=new StringBuffer("power the street").reverse();
		System.out.println(a);
		
		String c="this is the way";
		
		StringBuffer Buff=new StringBuffer();
		Buff.append(c);
		System.out.println(Buff.reverse());
				
		StringBuilder b=new StringBuilder("abcdef");
		System.out.println(b.reverse());
		
	}

}
