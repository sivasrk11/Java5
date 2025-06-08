package arraysImp;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class SmallestNoInArray6 {
	int [] givenArray= {8,7,4,5,3,2};
	Integer[] given={8,7,4,5,3,2};

	// Normal method

	public void findSmallest() {

		int smallest=Integer.MAX_VALUE;

		for(int i=0;i<givenArray.length;i++) {
			if(smallest>givenArray[i]) {
				smallest=givenArray[i];
			}	
		}
		System.out.println("smallest number is: "+smallest);	
	}

	//Using arrays

	public void usingArray() { 
		Arrays.sort(givenArray);
		System.out.println("Using array to find smallest: "+givenArray[0]);
	}

	// using collections

	public void collections() {
		List<Integer> list= Arrays.asList(given);
		Collections.sort(list);
		System.out.println("collections: "+list.get(0));
	}

	public static void main(String[] args) {
		SmallestNoInArray6 b=new SmallestNoInArray6();
		b.findSmallest();
		b.usingArray();
		b.collections();


	}

}
