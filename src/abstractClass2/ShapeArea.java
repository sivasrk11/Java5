package abstractClass2;

public class ShapeArea extends Shape {

	public void RectangleArea(int a,int b) {
		int c=a*b;
		System.out.println("Area of Rectangle: "+c);
	}

	public void SquareArea(int a) {
		int c=a*a;	
		System.out.println("Area of Square: "+c);
	}

	public void CircleArea(int a) {
		double c=3.14*a*a;
		System.out.println("Area of Circle: "+c);
	}

	public static void main(String [] args) {
		ShapeArea a=new ShapeArea();
		a.RectangleArea(2,3);
		a.SquareArea(2);
		a.CircleArea(2);
	}
}
