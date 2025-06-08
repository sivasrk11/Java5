package StaticKeyword;
import java.util.Scanner;

public class Student2 {
    
    
    String name;
    int age;
    int mark;
    static String college;
    static int count=0;
    int rollno=1000;
    
    static {
        Scanner s=new Scanner(System.in);
        System.out.println("Enter college");
        college=s.nextLine();
        
    }
    public Student2(String name, int age,int mark){
        this.name=name;
        this.age=age;
        this.mark=mark;
        count++;
        this.rollno+=count;
        
    }
    public void display(){
        System.out.println("Student rollno: "+this.rollno+
                " name: "+this.name+
                " age: "+this.age+" mark: "+this.mark+" college:"+this.college);
    }
    public static void main(String[] args) {
//        System.out.println("Main Method");
        Student2 s1=new Student2("ram",20,450);
        //s1.display();
        Student2 s2=new Student2("abi",20,480);
        Student2 s3=new Student2("arun",21,440);
        //s2.display();
        
        s1.college="PTU";
        s1.display();
        s2.display();
        s3.display();
        System.out.println("No of student:"+count);
    }
    
}
