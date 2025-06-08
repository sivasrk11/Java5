/* Write a program to check a character is vowel or not  */

package SwitchEg;

public class Switch {
	public static void main(String[] args) {
		
		String a="c";
		
		switch(a) {

		case "a","e","i","o","u":
			System.out.println("vowel");
		break;

		case "c","b","d","f","g","h","j","k","l","m","n","p","q","r","s","t","v","w","x","y","z":
			System.out.println("not a vowel");
		break;

		default:
			System.out.println("invalid data");
			break;
		}


	}

}
