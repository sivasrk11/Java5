package aaString;

import java.util.Scanner;

public class FindPositionChar9 {

	public static void main(String[] args) {
		
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the char: ");
		char ch=s.next().charAt(0);
		
		ch=Character.toLowerCase(ch);
		
		int ascii=ch;
		System.out.println(ascii);
		
		int position=ascii-96;                          // for caps starts at- 65, lowercase starts at- 97
		System.out.println("position: "+position);

	}

}
