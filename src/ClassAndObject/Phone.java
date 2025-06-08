package ClassAndObject; 

public class Phone {
	String model,color,Ramsize,InternalSize,camera,weight;
	double screensize;
	
	public void lock() {
	    System.out.println("lock");	
	}
	public void unlock() {
		System.out.println("unlock");
	}
	public void volumeincrease() {
		System.out.println("Volincrease");
	}
	public void volumedecrease() {
		System.out.println("VolDecrease");
	}
	public void ThumbScan() {
		System.out.println("Thumbscan");
	}
	
	public static void main(String [] args) {
		Phone P=new Phone();
		Phone P1=new Phone();
		P.color="Blue";
		P.model="C7";
		P.Ramsize="4GB";
		P.InternalSize="128GB";
		P.camera="14MP";
		P.weight="100gm";
		P.screensize=2.7;
		
		System.out.println(P.color);
		System.out.println(P.model);
		System.out.println(P.Ramsize);
		System.out.println(P.InternalSize);
		System.out.println(P.camera);
		System.out.println(P.weight);
		System.out.println(P.screensize);
		P.volumedecrease();		
	}

}
