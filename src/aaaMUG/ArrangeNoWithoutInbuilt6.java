package aaaMUG;

// arrange the array without in built
// mug

public class ArrangeNoWithoutInbuilt6 {
	public static void main(String[] args) {
		int[] arr = {5, 2, 7, 1, 3, 4, 6};

        // Bubble Sort
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {                // for descending order change to <
                    // Swap
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        System.out.print("Sorted array: ");
        for (int num : arr) {
            System.out.print(num + " ");
        }
	}
}
