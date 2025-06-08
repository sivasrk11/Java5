/* calculate attendance percentage find the student is eligible for exams or not   */

package aaOthers;

public class AttendancePercentage {
	public static void main(String[] args) {
		int absent=27;
			
		float tot=((100-absent)/100.0f) * 100;                        //  // Ensure floating-point division by using 100.0f
		System.out.println(tot);
		
		if (tot>=75) {
			System.out.println("Student eligible for exams");
		}
		else {
			System.out.println("Student not eligible for exams");
		}
	}

}
