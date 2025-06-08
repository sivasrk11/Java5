package aaString;



public class SplitString {
	
	public void split() {
		String a="indiaamerica";
		
		String rev=a.substring(0,5);
		String rev1=a.substring(5);
		
		System.out.println(rev+"\n"+rev1);
	}

	public static void main(String[] args) {
		SplitString a=new SplitString();
		a.split();

	}

}
