package aaString;

import java.util.HashMap;

public class CharNNNLAST {
	public static void main(String[] args) {
        String a = "aasbbiiienndcccsaand b";
        HashMap<Character, Integer> Map = new HashMap<>();

        // Count character occurrences
        for (char ch : a.toCharArray()) {
            Map.put(ch, Map.getOrDefault(ch, 0) + 1);
        }

        // Print characters with exactly 3 occurrences
        for (char ch : Map.keySet()) {
            if (Map.get(ch) == 3) {
                System.out.println(ch + "=" + Map.get(ch));
               //System.out.println(ch);
            }
        }
    }
}
