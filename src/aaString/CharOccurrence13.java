package aaString;

public class CharOccurrence13 {

	public static void main(String[] args) {
		// with itration
		String input="shAivasa";
		input=input.toLowerCase();
		
//		char find='a';
		
		int count=0;
		
		for(int i=0;i<input.length();i++) {
			if(input.charAt(i)=='a') {
				count++;
			}
		}
		System.out.println("No of count: "+count);
	
	// without itration
	
//	String input="shaivasa";
//	char find='a';
//	
//	input=input.toLowerCase();
//	String tofind=Character.toString(find).toLowerCase();
//	
//	int actualLength=input.length();
//	System.out.println("Actual:"+actualLength);
//	
//	input=input.replace(tofind, "");
//	
//	int afterLength=input.length();
//	System.out.println("After: "+afterLength);
//	
//	int count=actualLength-afterLength;
//	System.out.println("No. of count: "+count);
}
}
