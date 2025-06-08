package aaOthers;

// repeatedly add the digits of a until you get a single-digit result

public class SingleDigitResult {
	public void method1() {
		int a=1999987;

		while(a>=10) {
			int sum=0;
			while(a>0) {
				int b=a%10;
				sum+=b;
				a=a/10;
			}
			System.out.println("SUM: "+sum);
			a=sum;
		}
		System.out.println("FINAL: "+a);
	}

	public static void main(String[] args) {
		SingleDigitResult A=new SingleDigitResult();
		A.method1();

	}
}
