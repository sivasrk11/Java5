package strings;

public class ex3 {
	public static void main (String [] args) {
		
		String a="sivAaaa";
		
		int i=0; int count=0;
		System.out.println("length of a:"+a.length());
		
		while(i<a.length()) {
			char c=a.charAt(i);
			if (c=='a'||c=='A') {
				count++;
			}
			i++;
		}
		System.out.println("A count:"+count);
	}
}
