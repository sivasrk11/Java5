package aaOthers;

public class VotingAge {
	public static void main(String[] args) {
		
		int age=17;
		if (age >= 18 && age <= 120) {
			System.out.println("Eligible for Vote");
			}
		else if (age >=1 && age <= 17) {
			System.out.println("Not eligible for Vote");
		}
		else {
			System.out.println("Invalid age");
		}
	}

}
