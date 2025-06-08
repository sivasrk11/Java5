package aaString;

// https://www.youtube.com/watch?v=X57aeK3xIBU&list=PLLS0D9-W-1dmoSD9D-h0LxLSytAgyGDSB&index=13

public class VowelsFindNoOf6 {

	public static void main(String[] args) {
		String input="This is the way";
		int count=0;
		input=input.toLowerCase();
		
		for(int i=0;i<input.length();i++) {
			if(input.charAt(i)=='a'||input.charAt(i)=='e'||input.charAt(i)=='i'||input.charAt(i)=='o'||input.charAt(i)=='u') {
				count++;
			}
		}
		System.out.println("Vowels: "+count);
	}

}
