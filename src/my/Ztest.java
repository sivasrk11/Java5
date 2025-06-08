package my;

import java.util.Arrays;
import java.util.Scanner;

public class Ztest {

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

				System.out.println(output);
			}
}
