package aaString;

public class CharDuplicateRemove11 {

	public static void main(String[] args) {
		//String input = "ababcabc";
		String input = "ssiivvaa";
		//StringBuilder output = new StringBuilder();
		StringBuffer output=new StringBuffer();

		for (char ch : input.toCharArray()) {
			if (output.indexOf(String.valueOf(ch)) == -1) { // Check if character is already added
				output.append(ch);
			}
		}

		System.out.println("Output: " + output.toString());
		//System.out.println(output);

	}

}
