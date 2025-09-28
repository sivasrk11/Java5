package aaStringTop5;

public class Palindrome1 {
	
	
	public static void check() {
		String str1="this is the way";
		
		String rev=new StringBuilder(str1).reverse().toString();
		System.out.println("StringBuilder: "+rev);
	}

	public static void main(String[] args) {
		String str1="madam";
		String rev="";
	
		for(int i=0;i<str1.length();i++){
			rev=str1.charAt(i)+rev;
		}

		if(rev.equals(str1)){
			System.out.print("palindrome");
		}
		else{
			System.out.print("not"); 
		}
		System.out.println();
		check();

	}

}
