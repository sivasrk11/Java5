package aArray;

public class The2ndLargest7 {

	// mug

	public static void main(String[] args) {
        int[] arr = {10, 20, 5, 8, 3, 25};

        int firstLargest = Integer.MIN_VALUE, secondLargest = Integer.MIN_VALUE;
        
//        System.out.println(firstLargest);
//        System.out.println(secondLargest);

        for (int a : arr) {
            if (a > firstLargest) {
                secondLargest = firstLargest;
                firstLargest = a;
            } else if (a > secondLargest && a < firstLargest) {
                secondLargest = a;
            }
        }

        System.out.println("Second Largest: " + secondLargest);
    }
}
	
