package aaString;

// count only those characters that appear exactly 3 times consecutively

public class CharSevenLAST {
	public static void main(String[] args) {
        String a = "asbiiiennndcccsandd";
        int length = a.length();

        System.out.println("length= "+a.length());
        
        for (int i = 0; i < length - 2; i++) {
            char ch = a.charAt(i);

            // Check if the next two characters are the same
            if (a.charAt(i + 1) == ch && a.charAt(i + 2) == ch) {
                // Ensure it's exactly 3 occurrences (not more)
                if (i + 3 >= length || a.charAt(i + 3) != ch) {
                    //System.out.println(ch + "=3");
                    System.out.println(ch);
                }

                // Skip the next two characters to avoid duplicate counting
                i += 2;
            }
        }
    }
}
