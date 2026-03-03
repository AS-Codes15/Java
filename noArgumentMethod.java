class Example {
    int a;
    int b;
    int sum()
    {
        int c=a+b;
        return c;
    }
}
public class noArgumentMethod{
    public static void main(String[] args) {
        Example ob=new Example();
        ob.a=10;
        ob.b=20;
        System.out.println("sum="+ob.sum());
    }
}