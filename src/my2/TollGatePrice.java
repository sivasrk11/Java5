/* Toll gate */

package my2;
import java.util.Scanner;

public class TollGatePrice {
	public static void main(String[] args) {

		int rs;

		Scanner s = new Scanner(System.in);
		System.out.println("Enter the total Kms covered:");
		int km = s.nextInt();
		//		System.out.println(km);

		if (km<=10) {
			rs=km*11;
			System.out.println("Amount to pay: "+rs);
		}
		else if (km>10 && km<=100) {
			int second=km-10;
			rs=110+second*10;
			System.out.println("Amount to pay: "+rs);
		}
		else if (km>100) {
			int third=km-100;
			//			System.out.println(third);
			rs=110+900+third*9;
			System.out.println("Amount to pay: "+rs);
		}

	}

}
