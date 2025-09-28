package aaString;

public class Reverse3rdWordIMP3 {
public void method1() {
	
        String a="this is the way of";
		 
		 String [] arr=a.split(" ");
		 System.out.println("Length: "+arr.length);
		 if(arr.length<4) {
			System.out.println(a);
		 }
		 
		 else {
			 arr[2]=new StringBuilder(arr[2]).reverse().toString();
			 String re=String.join(" ", arr);
			 System.out.println(re);
		 } 
	}

	public static void main(String[] args) {
		Reverse3rdWordIMP3 A=new Reverse3rdWordIMP3();
		A.method1();
	}
}
