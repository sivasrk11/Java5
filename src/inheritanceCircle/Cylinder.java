package inheritanceCircle;

public class Cylinder extends Circle {
	double height,v;

	public Cylinder(double radius,int height) {
		super(radius);
		
		if (height<0) {
			this.height=0;
		}
		else {
			this.height=height;
		}		
	}
	public void getVolume() {
		v=this.getArea()*height;
		System.out.println("Volume of cylinder="+v);
	}
	public static void main(String [] args) {
		Cylinder CY1=new Cylinder (2,5);
		CY1.getVolume();
	}

}

