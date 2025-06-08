package constructor;

public class Constructor {
	String name,address;
	int age,mark,std;

	Constructor(String name,int age,int mark,int std, String address){
		this.name=name;
		this.age=age;
		this.mark=mark;
		this.std=std;
		this.address=address;
		System.out.println(" Constructor is running");
	}

	public void getDetails(){
		System.out.println(" Student name: "+name+ "\n age: "+age+ "\n mark: "+mark+ "\n std: "+std+ "\n address: "+address);
 
	}
	public static void main(String[] args) {

		Constructor s=new Constructor("aravind",20,450,10,"saram");
		s.getDetails();
		//        s.setDetails("Aravin kumar", 21, 460, 10, "saram");
		//        s.getDetails();
	}

}

