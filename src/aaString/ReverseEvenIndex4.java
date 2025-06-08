package aaString;

public class ReverseEvenIndex4 {
	
	// even index words should be printed in reverse
	
	public void method() {
		String input = "This is of simple Java program to test";
		
		String [] arr=input.split(" ");
		
		for(int i=0;i<arr.length;i++){
		    if(i%2==0){   // && i!=0
		        arr[i]=new StringBuilder(arr[i]).reverse().toString();
		    }
		}   
        System.out.println(String.join(" ",arr));
		
	}
	
	public static void main(String [] args) {
		ReverseEvenIndex4 a=new ReverseEvenIndex4();
		a.method();
	}

}
