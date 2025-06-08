package aaString;

public class Reverse3rdWordIMP3 {
public void method1() {
		
		String strr = "this is THE way";
        String[] arr = strr.split(" ");

        if (arr.length >= 3) {
            arr[2] = new StringBuilder(arr[2]).reverse().toString();
            String res=String.join(" ", arr);
            System.out.println(res);
            
           // System.out.println(String.join(" ", arr));
          //  System.out.println(arr[2]);
        }
        else {
        	String res=String.join(" ", arr);
            System.out.println(res);
        	//System.out.println(String.join(" ", arr));
        }    
	}

	public static void main(String[] args) {
		Reverse3rdWordIMP3 A=new Reverse3rdWordIMP3();
		A.method1();
	}
}
