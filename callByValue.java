class A{
    public void swap(int a, int b)
    {
        System.out.println("values before swap   "+"a= "+a + "  b= "+b);
        int temp=a;
        a=b;
        b=temp;
        System.out.println("values after swap   "+"a= "+a + "  b= "+b);
    }
}


public class callByValue {
    public static void main(String[] args) {
        int a=10; int b=20;
        A ob=new A();
        ob.swap(a,b);
        System.out.println("values in main after swap");
        System.out.println("a="+ a + "  b="+ b);
    }
}
