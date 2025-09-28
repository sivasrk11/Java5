/* Create a class named 'Student' with String variable 'name' and integer variable 'roll_no'. 
Assign the value of roll_no as '2' and that of name as "John" by creating an object of the class Student. */

package samples;

public class Student2 {
	String name;
	int roll_no;
	
	Student2(String name,int roll_no){
		this.name=name;
		this.roll_no=roll_no;	
	}
	public void display() {
		System.out.println(" Name: "+name+
				"\n Roll no: "+roll_no);
	}
	
public static void main(String [] args) {
	Student2 s1=new Student2("Shiva",34);
	s1.display();
}
	

}
