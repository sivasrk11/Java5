package aaOthers;

public class DiviBy3 {
	public static void main(String[] args) {
		
		int x=6;
		x %= 3;
		if (x == 0) {
			System.out.println("divisible by 3");
		}
		else {
			System.out.println("not divisible by 3");
		}
	}
}