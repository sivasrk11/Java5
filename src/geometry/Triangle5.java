/* Write a program to print perimeter of a triangle having sides of 3, 4 and 5 units
by creating a class named 'Triangle' with constructor having the three sides as its parameters */

package geometry;

public class Triangle5 {
	int a,b,c,d;

	Triangle5(int a,int b,int c){
		this.a=a;
		this.b=b;
		this.c=c;
		d=a+b+c;
	}
	public void display() {
		System.out.println(" value of A: "+a+
				"\n value of B: "+b+
				"\n value of C: "+c+
				"\n Perimeter of Triangle: "+d);
	}

	public static void main(String []args) {
		Triangle5 T1=new Triangle5(3,4,5);
		T1.display();
	}
}
