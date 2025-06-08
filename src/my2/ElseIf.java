package my2;

public class ElseIf {

	public static void main(String[] args) {

		int mark=79; 
		if (mark < 35) {
			System.out.println("fail");
		}
		else if (mark>=35 && mark<60) {
			System.out.println("pass");
		}
		else if (mark>=60 && mark<80) {
			System.out.println("second class");
		}
		else if (mark>=80 && mark<=100) {
			System.out.println("first class");
		}
		else {
			System.out.println("invalid data");
		}

	}

}
