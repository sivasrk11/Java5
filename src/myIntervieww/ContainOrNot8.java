package myIntervieww;

public class ContainOrNot8 {

	public static void main(String[] args) {
		
		int [] arr= {5,2,3,1,4,8,1,1};
		
		int find=80;
		boolean found=false;
		
		for (int number : arr) {
			
			if(number==find) {
			found=true;
			break;
			}	
		}
		
		if(found==true) {
			System.out.println("number present");
		}
		else {
			System.out.println("not present");
		}
	}

}
