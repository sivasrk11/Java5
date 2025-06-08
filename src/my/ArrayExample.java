package my;

public class ArrayExample {
public static void main(String[] args) {
	int a[]=new int[6];
	
	//int a=A.length;
	
//	A[0]=10;
//	A[1]=20;
//	A[2]=30;
//	A[3]=40;
//	A[4]=50;
	
	System.out.println("Array length: "+a.length);
		
	for(int i=0;i<a.length;i++) {
		a[i]=10*(i+1);
		System.out.println(a[i]);
	}
	
}
}
