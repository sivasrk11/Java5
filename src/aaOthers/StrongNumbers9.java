package aaOthers;

public class StrongNumbers9 {
	public static void main(String [] args) {
		
		int num=145,tot=0;	
		int rem;
		int originalNum=num;

		while (num>0)//145>0    145----> 1!+4!+5!=145----->strong number
		{
			rem=num%10;	
			
			int sum=1;
			for(int i=1;i<=rem;i++){
				sum=sum*i;
			}
			
			tot=tot+sum;
			num=num/10;
		}
		if (tot == originalNum) {
			System.out.println(originalNum + " is STRONG NUMBER");
		} else {
			System.out.println(originalNum + " is not a STRONG NUMBER");
		}
	}
}