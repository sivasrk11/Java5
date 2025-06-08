package aaString;
// https://www.youtube.com/watch?v=nd9FFE0WPjg&list=PLLS0D9-W-1dmoSD9D-h0LxLSytAgyGDSB&index=14

public class NoFromString17A {

	public static void main(String[] args) {
		String name = "sivarama123krish45";
		
		int tot=0; 
		for(int i=0;i<name.length();i++){
			char ch=name.charAt(i);

			if(Character.isDigit(ch)){
				tot=tot+Character.getNumericValue(ch);
			}
		}
		System.out.println(tot);
	}
}
