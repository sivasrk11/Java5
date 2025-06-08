package encapsulation;

public class wall {
	private double width;
	private double height;
	
//	wall(){	
//	}
	wall(double width,double height){
		if(width<0) {
			this.width=0.0;
		}
		else {
			this.width=width;
		}
	if (height<0) {
		this.height=0.0;
	}
	else {
		this.height=height;
	}
	}	
	public double getWidth() {
		return width;
	}
	public double getHeight() {
		return height;
	}
	public void setWidth(double width) {
		if(width<0) {
			this.width=0.0;
		}
		else {
			this.width=width;
		}
	}
	public void setHeight(double height) {
		if (height<0) {
			this.height=0.0;
		}
		else {
			this.height=height;
		}
	}
	public double getArea() {
		double a=width*height;
		return a;
	}
	
	public static void main(String [] args) {
		wall S=new wall(5,4);	
		System.out.println("area:"+S.getArea());
		S.setHeight(-1.5);
		System.out.println("width:"+S.getWidth());
		System.out.println("height:"+S.getHeight());
		System.out.println("area:"+S.getArea());		
	}
}
