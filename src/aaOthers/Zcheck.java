package aaOthers;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Scanner;

public class Zcheck {


	public static void main(String[] args) {

		String str1 = "listen";
		String str2 = "silent";
		
		if (str1.length() != str2.length()) {
			System.out.println("false");
		}

		char[] arr1 = str1.toCharArray();
		char[] arr2 = str2.toCharArray();

		Arrays.sort(arr1);
		Arrays.sort(arr2);

		if(Arrays.equals(arr1, arr2)) {
			System.out.println("anagam");
		}
		else {
			System.out.println("not");
		}

	}
}


