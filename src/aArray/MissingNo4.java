package aArray;

public class MissingNo4 {

	public static void main(String[] args) {
		int[] arr = {1,2, 4, 5, 6, 7};
		int n = 7;

		int sum = 0;

		for (int num : arr) {
			sum +=num;
		}
		
		int total = (n * (n + 1)) / 2;
		
		System.out.println("total: "+total);
		System.out.println("sum: "+sum);
		
		int missingNumber = total - sum;
		System.out.println("The missing number is: " + missingNumber);

	}

}
