package abstractClass2;

public class MarkStudentB extends Mark {
	int a,b,c,d;
	
	MarkStudentB(int a,int b,int c,int d){
		this.a=a;
		this.b=b;
		this.c=c;
		this.d=d;
	}
	
	public void getPercentage() {
		a=a%100;
		b=b%100;
		c=c%100;
		System.out.println(" Percentage of Subject A: "+a+"%"+
				"\n Percentage of Subject B: "+b+"%"+
				"\n Percentage of Subject C: "+c+"%"+
				"\n Percentage of Subject C: "+d+"%");
		
	}
	
	public static void main(String [] args) {
		MarkStudentB M=new MarkStudentB(80,50,15,95);
		M.getPercentage();
	}

}
