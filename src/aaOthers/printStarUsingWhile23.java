package aaOthers;

public class printStarUsingWhile23 {
	public static void main(String [] args) {
		int i=1,j=1,rows=6;
		
 		while (i<6) {
			while (i>=j) {
				System.out.print("*");
				j++;
			}
			System.out.println("");
			i++;	
			j=1;
		}		
	} 
	
}
