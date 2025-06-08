package my3;

import java.util.Scanner;

public class ATM {

	public static void main(String args[])  { 
		int balance=10000;
		Scanner s = new Scanner(System.in);

		while(true) {                              //??
			System.out.println("ATM");
			System.out.println("Enter 1 to withdraw: ");
			System.out.println("Enter 2 to deposit: ");
			System.out.println("Enter 3 to check balance: ");
			System.out.println("Enter 4 for EXIT");   

			int a = s.nextInt();
			switch(a) {
			case 1:

				System.out.println("Enter amount to witdraw: ");
				int withdraw = s.nextInt();

				if(withdraw<=balance) {
					balance=balance-withdraw;
					System.out.println("Amount withdrawed");
					System.out.println("Balance: "+balance);
				}
				else {
					System.out.println("insufficient balance");
				}
				break;
			case 2:
				System.out.println("Enter amount to deposit: ");
				int deposit = s.nextInt();

				if(deposit>=1) {
					balance+=deposit;
					System.out.println(balance);
				}
				else {
					System.out.println("Invalid amount");
				}
				break;

			case 3:
				System.out.println(balance);	
				break;

			case 4:
				System.exit(0); 
			}

		}	    

	}
}  
