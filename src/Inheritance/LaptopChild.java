package Inheritance;

public class LaptopChild extends DesktopParent {
	int touchpadSize;

	public LaptopChild (int prize,int RAM,int ROM,int weight,double displaysize,String brand,String Model,int touchpadSize) {
		super(prize,RAM,ROM,weight,displaysize,brand,Model);	
		this.touchpadSize=touchpadSize;

	}
	public void display1 () {
		System.out.println(" Touchpad: "+touchpadSize);
	}
	public void portable() {
		System.out.println("yes");
	}

	public static void main(String [] args) {
		LaptopChild L1=new LaptopChild(30000,8,340,400,15.7,"HP","HP123",3);
		L1.display();
		L1.display1();
		System.out.println("");
		L1.portable();
		L1.browse();

		//	System.out.println(L1.A);
	}
}
