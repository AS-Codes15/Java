class test {
    int a,b;
    test swap(test ob){
        System.out.println("values before swap   "+"a= "+a + "  b= "+b);
        int temp=ob.a;
        ob.a=ob.b;
        ob.b=temp;
        System.out.println("values after swap   "+"a= "+a + "  b= "+b);
        return ob;
    
    }
}
public class callByRef{
    public static void main(String[] args) {
        test ob=new test();
        ob.a=5;
        ob.b=7;
        ob=ob.swap(ob);
        System.out.println("valuesin main after swap   "+"a= "+ob.a + "  b= "+ob.b);
    }
}
