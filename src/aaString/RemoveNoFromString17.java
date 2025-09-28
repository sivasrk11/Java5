package aaString;

public class RemoveNoFromString17 {

	public static void main(String[] args) {
		String name = "sivarama123krish45";

		int tot=1;
		String a = name.replaceAll("\\D+", ""); 
		System.out.println("A: "+a);

		int n=Integer.parseInt(a);

		while(n>0){
			int b=n%10;
			tot=tot*b;
			n=n/10;
		}
		System.out.println(tot);
	}
}

