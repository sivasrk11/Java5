package abstractClass2;

public class AnimalDogs extends Animal{
	
    public void cats() {
		
	}
    
	public void dogs() {
		System.out.println("Dogs bark");
	}
	
	public static void main(String [] args) {
		AnimalDogs d=new AnimalDogs();
		d.dogs();
	}

}
