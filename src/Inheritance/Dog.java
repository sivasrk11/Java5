package Inheritance;

public class Dog extends AnimalParentForDog {
	
	public void bark(){
		System.out.println("barking...");
	} 

	public static void main(String args[]){  
		Dog d=new Dog();  
		d.bark();
		d.bite();
	}
}  

