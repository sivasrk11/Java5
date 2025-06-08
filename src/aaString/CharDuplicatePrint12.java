package aaString;

import java.util.HashMap;

public class CharDuplicatePrint12 {
	
//	public static void main(String [] args) {
//		String str = "programming";
//		HashMap<Character, Integer> map = new HashMap<>();
//
//		for (int i = 0; i < str.length(); i++) {
//			char ch = str.charAt(i);
//			map.put(ch, map.getOrDefault(ch, 0) + 1);
//		}
//
//		System.out.println("Duplicate characters are:");
//		for (char key : map.keySet()) {
//			if (map.get(key) > 1) {
//				System.out.println(key);
//			}
//		}
//	}
	
	public static void main(String[] args) {
	String str = "programming";

    for (int i = 0; i < str.length(); i++) {
        char ch = str.charAt(i);
        if (str.indexOf(ch) != str.lastIndexOf(ch)) {
            if (str.indexOf(ch) == i) {           // This ensures we print only once, str.indexOf(ch)-----> This returns the index of the first occurrence of the character ch in the string.
                System.out.println(ch);
            }
        }
    }
}
}


