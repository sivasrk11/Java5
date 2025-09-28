/* Assign and print the roll number, phone number and address of two students having names "Sam" and "John" 
respectively by creating two objects of class 'Student'.
*/ 

package samples;

public class Student3 {
	int roll_number,phone_number;
	String address;
	
	
	Student3(int roll_number,int phone_number,String address){
		this.roll_number=roll_number;
		this.phone_number=phone_number;
		this.address=address;
	}
	
	public void display() {
		System.out.println(" Roll_number: "+roll_number+
				"\n Phone_number: "+phone_number+
				"\n Address: "+address);
	}
	
	public static void main(String [] args) {
		Student3 sam=new Student3(1,229245,"12,A east, Pondy");
		Student3 John=new Student3(2,456324,"44 lily, Pondy");
		sam.display();
		System.out.println("");
		John.display();
	}
}

