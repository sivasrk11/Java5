/* Write a program to print the area of two rectangles having sides (4,5) and (5,8) respectively
by creating a class named 'Rectangle' with a method named 'Area' which returns the area and length and 
breadth passed as parameters to its constructor.*/

package geometry;

public class Rectangle6 {
	int B,H,area;
	  
	Rectangle6(int B,int H){
		this.B=B;
		this.H=H;
		area=B*H;
	}
	public void display() {
		System.out.println(" Height of rectangle: "+H+
				"\n Breadth of rectangle: "+B+
				"\n Area of rectangle: "+area);
	}
	
	public static void main(String [] args) {
		Rectangle6 R1=new Rectangle6(4,5);
		Rectangle6 R2=new Rectangle6(5,8);
		R1.display();
		System.out.println();
		R2.display();
		}
}
