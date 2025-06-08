/* Print number 1 to 20 except multiple of 2 & 3   */

package my3;

public class Print1To20Loop5 {
	public static void main(String[] args) {
		int n=21;
		//int count=0;
		
		for (int i=1;i<n;i++) {
			if (i%2!=0) {
				if (i%3!=0) {
					//count++;
					System.out.println(i);
				}	
			}	
		}
		//System.out.println("count: "+count);
	}

}
