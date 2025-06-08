package strings;

public class Ex1 {
	public static void main(String []args){
		
//        String a="shiva";
//        String b="shiva";
//        String c=new String("ram");
//        String d=new String("ram");
//        System.out.println(a==b);
//        System.out.println(c.equals(d));
//        System.out.println(a.length());
// ------------------------//       
        String a="shiva";
        String b="ram";
        System.out.println("concat: "+a.concat(b));
        System.out.println(b.charAt(1));
        
        System.out.println (String.valueOf(a.charAt(0)));        // converting char datatype into string by using String.valueOf 
        
        //System.out.println (a.valueOf(1));
        System.out.println ("A Length: "+a.length());
     }
}


