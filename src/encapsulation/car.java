package encapsulation;

public class car {
	
 private String name;
 private double topSpeed;
 private double top;
 
 
// car(String name,double topSpeed){
//	 this.name=name;
//	 this.topSpeed=topSpeed;//   m/s 
// }
 
 public String getName() {
	 return this.name;
 }
 public void setName(String name) {
	 this.name=name;
 }
 public double getTopSpeedMPS() {
	 return this.topSpeed;
 }
 public void setTopSpeed(double topSpeed) {
	 this.topSpeed=topSpeed;
 }
 public double getTopSpeedKMH() {
	 top=topSpeed*3.6;
	 return this.top;
 }
 
 public static void main(String [] args) {
	 car c1=new car();
	 
	 c1.setName("Mustangs");
	 c1.setTopSpeed(201);
	 System.out.println(c1.getName()+ " top speed in MPS is " + c1.getTopSpeedMPS());
	 System.out.println(c1.getName() + " top speed in KMH is " + c1.getTopSpeedKMH());
	// System.out.println(c1.getTopSpeedMPS());
	
 }
}
