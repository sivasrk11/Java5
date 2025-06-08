package myIntervieww;

import java.util.Arrays;
import java.util.HashSet;

public class MissingAlph15 {

	public static void main(String[] args) {
		
		String input="abcZ y";
		input= input.toLowerCase();                     // convert string into lowercase
        
		input=input.replace(" ", "");                   // remove spaces from string
		
		//System.out.println(input);
		
		String[] arr= input.split("");                  // split the string into character
		
		String[] alph= "abcdefghijklmnopqrstuvwxyz".split("");
		
		HashSet<String> set1=new HashSet<String>(Arrays.asList(arr));             // storing arr in hashset
		HashSet<String> set2=new HashSet<String>(Arrays.asList(alph));             // storing alph in hashset
		
		set2.removeAll(set1);
		
		System.out.println(set2);
	}

}
