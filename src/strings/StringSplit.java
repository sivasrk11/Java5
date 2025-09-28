package strings;

public class StringSplit {
	
	public void split() {
		String a="this is the ways";
		
		String [] s=a.split(" ");
		
		for (String string : s) {
			System.out.println(string);
		}
	}
	public static void main(String[] args) {
		StringSplit a=new StringSplit();
		a.split();
	}

	}
	
