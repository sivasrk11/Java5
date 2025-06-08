package aaString;

public class StringLength {

	//1
	public void method1() {
		String a="This is the way";

		System.out.println(a.length());
	}

	//2
	public void method() {
		String a="This is the way";
		int length=0;

		char[] ch=a.toCharArray();

		for(char c:ch) {
			length++;
		}
		System.out.println("L: "+length);
	}

	public void middle() {
		String a = "sivpramQ";
		int length = a.length();
		char middleChar;
		System.out.println("LENGTH: " + a.length()); 
		
		if (length % 2 == 0) {                                   // For even-length strings, this returns the first of the two middle characters
			middleChar = a.charAt(length / 2 - 1);
		}
		else {	                                                      // For odd-length strings, return the middle character
			middleChar = a.charAt(length / 2);
		}

		System.out.println("Middle character: " + middleChar);
	}


	public static void main(String[] args) {
		StringLength A=new StringLength();
		A.method();
		A.method1();
		A.middle();

	}

}
