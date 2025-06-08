package ClassAndObject;

public class Laptop {
	    String color,model;
	    int screensize,weight,length,breadth;
	 
	    public void on (){
	        System.out.println(" ON ");
	    }
	    public void off (){
	        System.out.println(" OFF ");
	    }
	    public void camera (){
	        System.out.println(" Camera ");
	    }
	    public void browsing (){
	        System.out.println(" Browse ");
	    }
	    public static void main(String [] args){
	        Laptop L=new Laptop();
	        Laptop L1=new Laptop();
	        L.model="A214";
	        L.color="silver";
	        System.out.println(L.model+"");
	        System.out.println(" ");
	        System.out.println(L.color);
	        L.off();
	    }
	}

