package aaString;

public class VowelCharCount5 {
	
	public static void vv() {
		String input = "aejekekudje";

		input=input.toLowerCase();

		int ac=0,ec=0,ic=0,oc=0,uc=0;

		for(int i=0;i<input.length();i++) {
			char ch=input.charAt(i);

			switch (ch) {
			case 'a': 
				ac++;
				break;

			case 'e':
				ec++;
				break;
				
			case 'i':
				ic++;
				break;
				
			case 'o':
				oc++;
				break;
				
			case 'u':
				uc++;
				break;
			}
		}
		System.out.println("a: "+ac);
		System.out.println("e: "+ec);
		System.out.println("i: "+ic);
		System.out.println("o: "+oc);
		System.out.println("u: "+uc);
	}
	
	public static void main(String[] args) {
		vv();
		String input = "This is of simple Java program to test";
		input=input.toLowerCase();

		int ac=0,ec=0,ic=0,oc=0,uc=0;

		for(char c:input.toCharArray()){
			if(c=='a') {
				ac++;
			}
			else if(c=='e') {
				ec++;
			}
			else if(c=='i') {
				ic++;
			}
			else if(c=='o') {
				oc++;
			}
			else if(c=='u') {
				uc++;
			}
		}
		System.out.println("a="+ac);
		System.out.println("e="+ec);
		System.out.println("i="+ic);
		System.out.println("o="+oc);
		System.out.println("u="+uc);
    }
}
