package myIntervieww;

import java.util.ArrayList;
import java.util.ListIterator;

public class Zz {

	public static void main(String[] args) {
		ArrayList <String> A=new ArrayList<>();

		A.add("TATA");
		A.add("Punch");                     //add
		A.add("nixon");
		A.add("Altroz");
		A.add("Altroz");
		
		ListIterator<String> listt=A.listIterator();
		while(listt.hasNext()) {
	    	System.out.println(listt.next());
	    }
		
		while(listt.hasPrevious()) {
	    	System.out.println(listt.previous());
	    }

	}

}
