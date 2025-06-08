package arraysImp;

public class Array2 {

	public static void main(String[] args) {
		int[][] array = {{1, 2, 3},{4, 5, 6, 7},{8, 9}};

		// Print the number of rows
		System.out.println("Total Number of rows: " + array.length);

		// Print the size of each row (number of columns in each row)
		for (int i = 0; i < array.length; i++) {
			System.out.println("Row " + i + " size: " + array[i].length);
		}

	}

}
