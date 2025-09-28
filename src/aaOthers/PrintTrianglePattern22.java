package aaOthers;

public class PrintTrianglePattern22 {

	public void right() {                        // right angle triangle pattern
		for(int i=0;i<=5;i++) {
			for(int j=0;j<=5;j++) {
				if(i>=j) {
					System.out.print("*");
				}
			}
			System.out.println();
		}
	}

	public void Inverted() {                    // Inverted Right-Angled Triangle
		for(int i=5;i>=0;i--) {
			for(int j=0;j<=5;j++) {
				if(i>=j) {
					System.out.print("*");
				}
			}
			System.out.println();
		}
	}
	
	public void inverted2() {
		for(int i=0;i<=5;i++) {
			for(int j=0;j<=5;j++) {
				if(i<=j) {
					System.out.print("*");
				}		
			}
			System.out.println();
		}
	}
	

	public static void main(String [] args) {
		PrintTrianglePattern22 a=new PrintTrianglePattern22();
		//a.Inverted();
		a.right();
		a.inverted2();
	}
}
