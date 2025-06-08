package myIntervieww;

import java.util.Scanner;

public class CallMinCalc {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the Time of call(A):");
		String A=s.next();

		System.out.println("Enter the Day(B):");
		String B=s.next();

		System.out.println("Enter the call duration(C):");
		String C=s.next();

		int TimingHrs = Integer.parseInt(C.substring(0,2));
		int TimingMin = Integer.parseInt(C.substring(3,5));
		int TotalTiming=(TimingHrs*60)+TimingMin;
		System.out.println("Total call duration in Min:"+TotalTiming+" min");

		int TimeHrs = Integer.parseInt(A.substring(0,2));
		int TimeMin = Integer.parseInt(A.substring(3,5));
		//    System.out.println(TimeHrs);
		//    System.out.println(TimeMin);

		if(B.equals("Saturday")||B.equals("Sunday")||B.equals("saturday")||B.equals("sunday")) {
			double RS=(double)TotalTiming*0.15;
			System.out.println("rupees(weekend):"+RS);
		}
		else {
			if (TimeHrs>=8 && TimeHrs<=18 && TimeMin<=00 ) {
				double RS=(double)TotalTiming*0.25;
				System.out.println("rupees(weekdays1):"+RS);
			}
			else {
				double RS=(double)TotalTiming*0.15;
				System.out.println("rupees(weekdays2):"+RS); 
			}
		}  

	}

}
