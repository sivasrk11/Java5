package arraysImp;

// 2D  3*3 array

public class Transpose2 {
	public static void main(String [] args) {
		int [][]original= {{1,2,3},{6,3,5},{5,8,5}};
		int [][]transpose=new int[3][3];
		
        // transposing
		for(int i=0;i<3;i++) {
			for(int j=0;j<3;j++) {
				transpose[i][j]=original[j][i];
			}
		}
		
		//print original array
		for(int i=0;i<3;i++) {
			for(int j=0;j<3;j++) {
				System.out.print(original[i][j]+" ");
			}
			System.out.println();
		}
		System.out.println();
		
		// print transpose array 
		for(int i=0;i<3;i++) {
			for(int j=0;j<3;j++) {
				System.out.print(transpose[i][j]+" ");
			}
			System.out.println();
		}
	}
}
