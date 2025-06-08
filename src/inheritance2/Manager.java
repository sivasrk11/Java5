package inheritance2;

public class Manager extends Member {
	String Department;
	
	public Manager(String Name,String address,int Age,int PhoneNumber,int salary,String Department) {		
		super(Name,address,Age,PhoneNumber,salary);
		this.Department=Department;
	}
	
	public void Depa(){
		System.out.println(" Department:"+Department);
	}
	
public static void main(String [] args) {
	Manager M1=new Manager("Ram","no-1,3 rd cross",25,229162,80000,"Engg");
	M1.printsalary();
	M1.Depa();
}
}

