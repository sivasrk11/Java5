package constructor;

public class ConsThis {
	String model,color,Ramsize,InternalSize,camera;
	double screensize;
	
	ConsThis( String model,String color,String Ramsize,String InternalSize,String camera,double screensize){
		this.model=model;
		this.color=color;
		this.Ramsize=Ramsize;
		this.InternalSize=InternalSize;
		this.camera=camera;
		this.screensize=screensize;
}
	ConsThis(){
		this("not","not","not","not","not",8);
	}
	
	//Constructor overloading
	ConsThis(String model,String color,double screensize){
		this(model,color,null,null,null,screensize);
	}
	
	public void display() {
		System.out.println(" Model: "+model+
				"\n Color: "+color+
				"\n Ram: "+Ramsize+
				"\n Internal memory: "+InternalSize+
				"\n Camera MP: "+camera+
				"\n Display size: "+screensize);
	}
	public static void main(String [] args) {
		ConsThis p1= new ConsThis("A78","blue","5GB","128GB","14MP",1.4);
		ConsThis p2= new ConsThis("A55","white",1.9);
		ConsThis p3= new ConsThis();
		
		p1.display();
        System.out.println("");
		p2.display();
		System.out.println("");
		p3.display();;
	}
}
