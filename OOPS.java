class Pen{
    String color;
    String type;
    public void write()
    {
        System.out.println("write something");
    }
    public void printColor(){
        System.out.println(this.color);
    }
}

class Student{
    String name;
    int age;
     public void printInfo(){
        System.out.println(this.name);
        System.out.println(this.age);
     }
}

public class OOPS {
    public static void main(String[] args) {
      /*   Pen pen1=new Pen();
       pen1.color="blue";
        pen1.type="gel";
        pen1.write();  

        Pen pen2=new Pen();
        pen2.color="blue";
        pen2.type="ballpoint";

        pen1.printColor();
        pen2.printColor();  */

        Student s1= new Student();
        s1.name="archana";
        s1.age=20;

        s1.printInfo();


    } 

}
