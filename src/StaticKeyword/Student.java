package StaticKeyword;

public class Student {
    String name;
    int age;
    int mark;
    static String college="";
    
    public Student(String name, int age,int mark){
        this.name=name;
        this.age=age;
        this.mark=mark;
        
    }
//    public void display(){
//        System.out.println("Student name: "+this.name+
//                " age: "+this.age+" mark: "+this.mark+" college:"+this.college);
//    }
    
    public void display(){
        System.out.println("Student name: "+name+
                " age: "+age+" mark: "+mark+" college:"+college);
    }
    
    public static void main(String[] args) {
        college="PEC";
        Student s1=new Student("ram",20,450);       
        Student s2=new Student("abi",20,480);
        s1.display();
        s2.display();
//        college="PTU";
//        s1.display();
//        s2.display();
    }
}
