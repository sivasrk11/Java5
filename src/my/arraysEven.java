/* print the array of even numbers */

package my;

public class arraysEven {
	public static void main(String [] args) {
		int i;
		int b[]=new int[5];
//		b[0]=2;
//		b[1]=4;
//		b[2]=6;
//		b[3]=8;
//		b[4]=10;
		System.out.println("length="+b.length);
		
		for (i=0;i<b.length;i++) {
			b[i]=2*(i+1);
			System.out.println(b[i]);
		}
	}

}
