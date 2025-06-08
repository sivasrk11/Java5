package aArray;

import aaOthers.Zcheck;

// print odd numbers first followed by even numbers.

public class One1 {
	public void method1() {

		int [] arr= {1,2,3,4,5,6,7}; 

		for(int num:arr) {
			if(num%2!=0) {
				System.out.println(num);
			}
		}
		for(int num:arr) {
			if(num%2==0) {
				System.out.println(num);
			}
		}

	}


	public static void main(String[] args) {
		One1 A=new One1();
		A.method1();
	}
}
