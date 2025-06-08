package my3;

public class ForSumNaturalNumbers {
	public static void main(String[] args) {

		int num = 4, sum = 0;

		for(int i = 1; i <= num; ++i)
		{
			sum += i;        
		}

		System.out.println("sum="+sum);
	}

}
