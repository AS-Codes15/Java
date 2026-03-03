/*interface Parent{
    default void sayHello(){
        System.out.println("hello");
    }
}
class Child implements Parent{

}
public class defaultMethod {
    public static void main(String[] args) {
        Child obj = new Child();
        obj.sayHello();
            
        
    }
}*/


interface A{
    default void sayHello(){
        System.out.println("A says hello");
    }
}

interface B{
    default void sayHello(){
        System.out.println("B says hello");
    }
}

public class defaultMethod implements A,B {
    public static void main(String[] args) {
        defaultMethod obj=new defaultMethod();
        obj.sayHello();
        
    }
    public void sayHello(){
        A.super.sayHello();
        B.super.sayHello();
    }
}