package inheritance2;

public class Member {
	
	String Name,address;
	int Age,PhoneNumber,salary;

	public Member(String Name,String address,int Age,int PhoneNumber,int salary) {
		this.Name=Name;
		this.address=address;
		this.Age=Age;
		this.PhoneNumber=PhoneNumber;
		this.salary=salary;
	}
	
	public void printsalary() {
	//System.out.println("salary:"+salary);
	System.out.println(" salary:"+salary+"\n Name:"+Name+
			"\n Address:"+address+
			"\n Age:"+Age+
			"\n PhoneNumber:"+PhoneNumber);
}
}
