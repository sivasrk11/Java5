package inheritanceCircle;

public class Circle {
	double radius;

	public Circle(double radius) {
		if (radius<0) {
			this.radius=0;
		}
		else {
			this.radius=radius;
		}		
	}
	public double getArea() {
		double c=radius*radius*3.14;
		return c;
	}
	public static void main(String [] args) {
		Circle C1=new Circle(2);
		System.out.println(C1.getArea());
		//C1.getArea();

	}
}
