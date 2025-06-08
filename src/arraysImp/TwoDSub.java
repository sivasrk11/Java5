package arraysImp;

import java.util.Scanner;

public class TwoDSub {
	public static void main(String[]args) {
	    int row,column,row1,column1;
        Scanner s=new Scanner(System.in); 
        System.out.println("Enter row size:");
        row = s.nextInt();
        System.out.println("Enter column size:");
        column = s.nextInt();
        int [][] arr=new int[row][column];
        int [][] tot=new int[10][10];
        
        System.out.println("Enter row size:");
        row1 = s.nextInt();
        System.out.println("Enter column size:");
        column1 = s.nextInt();
        int [][] arr1=new int[row1][column1];
        
        for (int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                System.out.println("Enter array value:arr["+i+"]["+j+"]");
                arr[i][j]=s.nextInt();
            }
        }
        
        for (int i=0;i<arr1.length;i++){
            for(int j=0;j<arr1[i].length;j++){
                System.out.println("Enter array value:arr1["+i+"]["+j+"]");
                arr1[i][j]=s.nextInt();
            }
        } 
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println("");          
        }
        
        for(int i=0;i<arr1.length;i++){
            for(int j=0;j<arr1[i].length;j++){
                System.out.print(arr1[i][j]+" ");
            }
            System.out.println(""); 
	}
        System.out.println("");
        
        for (int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
               tot[i][j]=arr[i][j]-arr1[i][j];
               System.out.print(tot[i][j]+" ");
            }
               System.out.println("");
            }
        }     
}


