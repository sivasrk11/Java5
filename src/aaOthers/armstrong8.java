package aaOthers;

import java.util.Scanner;

public class armstrong8 {
	public static void main(String[] args) {      //  1634=1^4+6^4+3^4+4^4=1634---- armstrong number
		
		Scanner s=new Scanner(System.in);
        System.out.println("Enter number to check: ");
        int number=s.nextInt();
        
        int count=0;int result=0;int reminder=0;
        int a=number; int check=number;
       
        while(number>0) {
            number=number/10;
            count++;
        }
        
        while(a>0){
            reminder=a%10;
            result += Math.pow(reminder, count);
            a=a/10;
        }
        System.out.println("result:"+result);
        
        if(check==result){
            System.out.println("It is armstrong number");
        }
        
        else{
             System.out.println("not a Armstrong number");
        }
        s.close();
     
    }
}