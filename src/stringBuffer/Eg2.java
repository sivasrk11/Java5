// String Buffer

package stringBuffer;

public class Eg2 {
	public static void main(String [] args) {
		
		// append()
		
		StringBuffer A=new StringBuffer("this is sparta");
		System.out.println(A);
		A.append(" country");
		System.out.println(A);  // this is sparta country
		
		//insert()
		StringBuffer B=new StringBuffer("this sparta");
		System.out.println(B);
		B.insert(4," is");
		System.out.println(B); // this is sparta
		
		//replace()
		StringBuffer C=new StringBuffer("this was sparta");
		System.out.println(C);
		C.replace(5,8,"is");
		System.out.println(C); // this is sparta
		
		//delete()
		StringBuffer D=new StringBuffer("How this is sparta");
		System.out.println(D);
		D.delete(0,4);
		System.out.println(D); // this is sparta
		
		//reverse()
		StringBuffer E=new StringBuffer("siva");
		System.out.println(E);
		E.reverse();
		System.out.println(E); // avis
	}

}
