package myIntervieww;

public class ExtractNoFromString14 {

	public static void main(String[] args) {
		String input="THis is the Way1234";
		int count=0;

		String inp=input.toLowerCase();
		char [] cha= inp.toCharArray();


		for(int i=0;i<input.length();i++) { 

			if(Character.isDigit(cha[i])) {
				count+=Character.getNumericValue(cha[i]);
			}	
		}
		System.out.println("Total: "+count);
	}
}

