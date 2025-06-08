package aaString;

public class ReverseWordsSentence2 {

	public static void main(String[] args) {
		
		String given="This is the way of";
		String rev="";

		String[] arr=given.split(" ");
		
		for(int i=0;i<arr.length;i++) {
			rev=arr[i]+" "+rev;	
		}
		
//		for(String b:arr) {
//			rev=b+" "+rev;
//		}
		
		System.out.println(rev);
	}

}

