package inheritance2;

public class Employee extends Member{
	String specialization;
	
	public Employee(String Name,String address,int Age,int PhoneNumber,int salary,String specialization) {
		super(Name,address,Age,PhoneNumber,salary);
		this.specialization=specialization;
	}
	
	public void speci(){
		System.out.println("specilization:"+specialization);
	}
	
	public static void main(String [] args) {
		Employee E1=new Employee("Shiva","11B",23,567352,50000,"ECE");
		E1.printsalary();
		E1.speci();
	}

}



