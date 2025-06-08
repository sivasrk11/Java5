/* Two Dimensional array*/

package arraysImp;
import java.util.Scanner;

public class TwoD1 {
	public static void main(String[]args) {

		Scanner s=new Scanner(System.in);
		
		System.out.println("Enter row size:");
		int a = s.nextInt();
		System.out.println("Enter column element:");
		int b = s.nextInt();
		
		int [][] arr=new int[a][b];
		
		System.out.println("LENGTH: "+arr.length);                             // it gives ROW size only [a]

		for (int i=0;i<arr.length;i++){
			for(int j=0;j<arr[i].length;j++){                                  // arr[i].length gives only column size
				//System.out.println("----"+arr[i].length);
				System.out.println("Enter array value:array["+i+"]["+j+"]");
				arr[i][j]=s.nextInt();
			}
		}
		
		// print the array
		for(int i=0;i<arr.length;i++){
			for(int j=0;j<arr[i].length;j++){
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
	}

}
