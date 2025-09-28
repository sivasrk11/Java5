/* Write a program to print the area of a rectangle by creating a class named 'Area' having two methods. 
First method named as 'setDim' takes length and breadth of rectangle as parameters and 
the second method named as 'getArea' returns the area of the rectangle. 
Length and breadth of rectangle are entered through keyboard */

package geometry;
import java.util.Scanner;

public class AreaMethod1 {
	int length;
	int breadth;
	
	public void setDimension(int length,int breadth) {
		this.length=length;
		this.breadth=breadth;
	}
	public int getArea () {
		return length*breadth;
	}
	
	public static void main(String []args) {

		AreaMethod1 area=new AreaMethod1();
		area.setDimension(7, 9);
		System.out.println("Area of rectangle: "+area.getArea());
		
	}

}
