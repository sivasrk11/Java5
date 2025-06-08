package aaString;


// https://www.youtube.com/watch?v=WRR24zKsn8M&list=PLLS0D9-W-1dmoSD9D-h0LxLSytAgyGDSB&index=12

public class LeadingAndTrailing {
	
	String input="  This is the way  ";
	
	// using trim function
	public void trim() {
		System.out.println("Original--"+input);
		System.out.println(input.trim());
	}
	
	// using strip function
	public void strip() {
		System.out.println(input.strip());
	}
	
	public static void main(String[] args) {
		
		LeadingAndTrailing a= new LeadingAndTrailing();
		a.trim();
		a.strip();
	}

}
