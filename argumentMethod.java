 class Example {
    int sum(int a,int b)
    {
        int c=a+b;
        return c;
    }

}

 public class argumentMethod {
      public static void main(String[] args) {
        Example ob=new Example();
        System.out.println("sum="+ob.sum(10,20));
      }
    
}
