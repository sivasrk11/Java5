package aaaMUG;

public class The2ndLargest7 {

	// mug

	public static void main(String[] args) {
        int[] arr = {10, 20, 5, 8, 3, 25};

        int first = Integer.MIN_VALUE, second = Integer.MIN_VALUE;
        
//        System.out.println(firstLargest);
//        System.out.println(secondLargest);

        for (int a : arr) {
            if (a > first) {
                second = first;
                first = a;
            } else if (a > second && a < first) {
                second = a;
            }
        }

        System.out.println("Second Largest: " + second);
    }
}
	
