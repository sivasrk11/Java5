package aaString;

public class VowelsEliminate7 {
	
	// eliminate the vowels
	
	public static void main(String [] args) {
		String a="this is the wayo";
		
		a=a.replaceAll("[AEIOUaeiou]", "*");
		System.out.println(a);
	}

}
