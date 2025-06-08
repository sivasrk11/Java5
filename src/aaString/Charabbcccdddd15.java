package aaString;

public class Charabbcccdddd15 {
	public static void main(String[] args) {
		
        String input = "abcd";
        
        StringBuilder output = new StringBuilder();

        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);
            output.append(String.valueOf(ch).repeat(i + 1));        // String.valueOf(ch) converts the character to a string.
        }

        System.out.println(output);
    }
}
