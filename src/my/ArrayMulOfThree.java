/* print the array of mul of 3  */

package my;

public class ArrayMulOfThree {
	public static void main(String [] args) {
		
		int [] a=new int[10];
		
		for (int i=0;i<a.length;i++) {
			a[i]=3*(i+1);
			System.out.println(a[i]);
		}

}
}
