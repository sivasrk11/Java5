package aaString;

import java.util.HashMap;
import java.util.LinkedHashMap;

public class CharOccurrenceALL14 {
	
	public void method1() {
		String a="sSivaramaKrisHNan ";
		String first=a.toLowerCase();
		
		for(int i=0;i<a.length();i++ ) {
			char c=first.charAt(i);
			int count=0;
			
			for(int j=0;j<a.length();j++) {
				if(first.charAt(j)==c) {
					count++;
				}
			}
			System.out.println(first.charAt(i)+"-"+count);
		}	
	}
	public void hashmap() {                                 // got this code from chatgpt using hashmap to ignore redundant count, i don't understand this code
		 String a = "SivaramaKrisHNan";

	         a = a.toLowerCase();
	       // HashMap<Character, Integer> frequencyMap = new HashMap<>();             //Insertion order is not maintained 
	       LinkedHashMap<Character, Integer> map = new LinkedHashMap<>();             // Insertion order is maintained

	        // Count the frequency of each character
	        for (char ch : a.toCharArray()) {
	        	map.put(ch, map.getOrDefault(ch, 0) + 1);
	        }
	        // Print the result
	        for (HashMap.Entry<Character, Integer> entry : map.entrySet()) {
	            System.out.println(entry.getKey() + " - " + entry.getValue());
	        }
	    }
	public static void main(String[] args) {
		CharOccurrenceALL14 obj=new CharOccurrenceALL14();
		obj.hashmap();
		//obj.method1();
	}

}
