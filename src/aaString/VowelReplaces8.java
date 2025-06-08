package aaString;

public class VowelReplaces8 {

	//https://www.youtube.com/watch?v=L2Jmc2EobTM&list=PLLS0D9-W-1dmoSD9D-h0LxLSytAgyGDSB&index=11
	
	public static void main(String[] args) {
		String a="this is the wayo";		
		
		//1
		char[] arr= a.toCharArray();
		
		//System.out.println(arr);
		
		for(int i=0;i<arr.length;i++) {	
			if(arr[i]=='a'||arr[i]=='e'||arr[i]=='i'||arr[i]=='o'||arr[i]=='u') {
				arr[i]='&';
			}
		}
		System.out.println(arr);		
		
		//2
//		String fina=a.replaceAll("[AEIOUaeiou]", "*");
//		System.out.println(fina);

	}

}
