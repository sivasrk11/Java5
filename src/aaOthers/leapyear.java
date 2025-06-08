package aaOthers;

public class leapyear {
	public static void main(String[] args) {
		
		int x=2024;
		int y=4;
		
		int a = x % y;
		if (a==0) {
			System.out.println(x+ " is a leap year.");
		}
		else {
			System.out.println(x+ " is not leap Year.");
		}
	}

}
