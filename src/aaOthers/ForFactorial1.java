package aaOthers;

public class ForFactorial1 {
	public static void main(String[] args) {

		int num=5, sum=1;
		for(int i = 1; i <= num; i++)
		{
			sum*=i;
		}
		System.out.println("Sum = " + sum);
	}

}
