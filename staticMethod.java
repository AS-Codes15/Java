interface A{
    static void sayHello(){
        System.out.println("Hello !");
    }
}
public class staticMethod implements A{
    public static void main(String[] args) {
        
        A.sayHello();
    }
}
