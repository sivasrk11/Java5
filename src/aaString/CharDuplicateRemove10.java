package aaString;

// remove duplicates
import java.util.Iterator;
import java.util.LinkedHashSet;

public class CharDuplicateRemove10 {

	public void useLinkedHashSet() {
		String str = "ssiivvaa";

		LinkedHashSet<Character> seen = new LinkedHashSet<>();
		//HashSet<Character> seen=new HashSet<>();                      // insertion order is not maintained

		for (char c : str.toCharArray()) {	
				seen.add(c);
		}
		Iterator<Character> iter=seen.iterator();
		while(iter.hasNext()) {
			System.out.print(iter.next());
		}
	}


	public static void main(String[] args) {

		CharDuplicateRemove10 a=new CharDuplicateRemove10();
		a.useLinkedHashSet();
	}
}
