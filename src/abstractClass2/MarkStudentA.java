package abstractClass2;

public class MarkStudentA extends Mark {
	int a,b,c;
	
	MarkStudentA(int a,int b,int c){
		this.a=a;
		this.b=b;
		this.c=c;
	}
	
	public void getPercentage() {
		a=a%100;
		b=b%100;
		c=c%100;
		System.out.println(" Percentage of Subject A: "+a+"%"+
				"\n Percentage of Subject B: "+b+"%"+
				"\n Percentage of Subject C: "+c+"%");	
	}
	
	public static void main(String [] args) {
		MarkStudentA M=new MarkStudentA(50,60,71);
		M.getPercentage();
	}

}
