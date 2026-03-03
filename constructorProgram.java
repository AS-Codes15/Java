class Example{
    int a;
    int b;
    int sum()
    {
        int c=a+b;
        return c;
    }

    Example(int a,int b){
        this.a=a;
        this.b=b;
    }
}

public class constructorProgram {
    public static void main(String[] args) {
        Example ob=new Example(10,20);
        System.out.println("sum = "+ob.sum());

    }
}
