package stringBuffer;

public class Eg1 {

	public static void main(String[] args) {

		// methods in StringBuffer
		
      StringBuffer name=new StringBuffer("Shivaram");
      System.out.println(name.reverse());
      
      StringBuffer name1=new StringBuffer("Shivaram");
      System.out.println("Replace: "+name1.replace(0, 5, "hari"));
      
      StringBuffer name2=new StringBuffer("Shivaram");
      System.out.println("Delete: "+name2.delete(0, 2));
      
      StringBuffer name3=new StringBuffer("Shivaram");
      System.out.println("insert: "+name3.insert(0, "ram"));
      
      System.out.println("capacity: "+name3.capacity());

	}

}
