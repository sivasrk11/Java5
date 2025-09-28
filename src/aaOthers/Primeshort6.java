package aaOthers;

import java.math.BigInteger;

public class Primeshort6 {

	public static void main(String[] args) {
		BigInteger number = new BigInteger("104728"); // 104729 is a prime number

		// Check if the number is prime with a certainty level of 100
		if (number.isProbablePrime(100)) {
			System.out.println(number + " is prime.");
		} else {
			System.out.println(number + " is not prime.");
		}
	}
}


