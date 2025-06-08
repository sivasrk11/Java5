package constructor;

public class constructorOverloading {
	String model,color,Ramsize,InternalSize,camera;
	double screensize;
	
	constructorOverloading( String model,String color,String Ramsize,String InternalSize,String camera,double screensize){
		this.model=model;
		this.Ramsize=Ramsize;
		this.color=color;
		this.InternalSize=InternalSize;
		this.camera=camera;
		this.screensize=screensize;
}
	//Constructor overloading
	
	constructorOverloading( String model,String color,String Ramsize,String InternalSize,String camera){ 
		this(model,color,Ramsize,InternalSize,camera,0);
	}
	
	public void display() {
		System.out.println(" Model: "+model+"\n Color: "+color+"\n Ram: "+Ramsize+"\n Internal memory: "+InternalSize+"\n Camera MP: "+camera+
				"\n Display size: "+screensize);
	}
	public static void main(String [] args) {
		constructorOverloading p1= new constructorOverloading("A78","blue","5GB","128GB","14MP",1.4);
		constructorOverloading p2= new constructorOverloading("A79","black","6GB","240GB","20MP");
		p1.display();
		System.out.println("");
		p2.display();
	}
}
