package encapsulation;

public class Class1 {
	
	private int mark1;
	private String name;
	
	public Class1(int mark1,String name){
		this.mark1=mark1;
		this.name=name;
	}
	
public int getmark() {
	return this.mark1;
}

public void setmark(int mark1) {
	this.mark1=mark1;
}

public static void main (String [] args) {
	Class1 S=new Class1(66,"ram");
	
}
}
