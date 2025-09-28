package aaaMUG;

// Reverse numbers at odd index
public class ReverseNoOddIndex8 {
	public static void main(String [] args) {
		int [] arr= {12,15,89,46,35,96};
		
		for (int i = 0; i < arr.length; i++) {
            if (i % 2 != 0 ) { // && i!=1
                arr[i] = Integer.parseInt(new StringBuilder(String.valueOf(arr[i])).reverse().toString());
            }
            System.out.print(arr[i] + " ");
        }
    }
}

