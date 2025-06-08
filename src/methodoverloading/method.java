package methodoverloading;

public class method {
	int a,b,c,d;
	
	public method(int a,int b, int c,int d) {   // constructor
		this.a=a;
		this.b=b;
		this.c=c;
		this.d=d;
	}
	public void add() {
		System.out.println(a+b+c+d);
	}
	public void add(int a1) {
		System.out.println(a+a1);
	}
	public void add(int b1,int b2,int b3) {
		System.out.println(b1+b2+b3);
	}
	public static void main(String [] args) {
		method M1=new method(1,1,1,1);
		M1.add();
		M1.add(2);
		M1.add(5,5,5);
	}

}
