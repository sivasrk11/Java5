package Inheritance;

public class DesktopParent {
	int prize,RAM,ROM,weight;
	String brand,Model;
	double displaysize;

	// int A=23;

	public DesktopParent(int prize,int RAM,int ROM,int weight,double displaysize,String brand,String Model) {
		this.prize=prize;
		this.RAM=RAM;
		this.ROM=ROM;
		this.weight=weight;
		this.displaysize=displaysize;
		this.brand=brand;
		this.Model=Model;
	}

	public void browse() {
		System.out.println("browse");
	}
	public void gaming () {
		System.out.println("Gaming");
	}
	public void programming() {
		System.out.println("Programming");
	}
	public void portable() {
		System.out.println("NO");
	}

	public void display() {
		System.out.println(" Brand: "+brand+"\n Model: "+Model+"\n Prize: "+prize+"\n RAM: "+RAM+"\n ROM: "+ROM+"\n Display size: "+displaysize+
				"\n Weight: "+weight);
	}

	public static void main(String [] args) {
		DesktopParent D1=new DesktopParent(30000,8,340,400,15.7,"HP","HP123");
		D1.display();
		D1.gaming();
	}
}
