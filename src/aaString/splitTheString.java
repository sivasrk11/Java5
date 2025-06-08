package aaString;

public class splitTheString {
	 public static void main(String []args){
         String a="this is sparta";
         
         String[] result = a.split(" ");
         
         for(String r:result ){
              System.out.print(r+",");
         }
         
         System.out.println("");
        System.out.println(result.length);
     }
}


