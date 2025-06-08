package SwitchEg;

public class SwitchExampleProgram {
	public static void main(String[] args) {

		String b="Wednesda";
		
		switch(b){
		case "monday":
			System.out.println("Today is monday");
			break;
		case "tuesday":
			System.out.println("Today is tuesday");
			break;
		case "Wednesday":
			System.out.println("Today is wednesday");
			break;
		case "Thursday":
			System.out.println("Today is Thursday");
			break;
		case "Friday":
			System.out.println("Today is friday");
			break;
		case "Saturday":
			System.out.println("Today is Saturday");
			break;
		default:
			System.out.println("Today is sunday");
			break;

		}
	}
}
