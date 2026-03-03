import java.util.Scanner;

public class Add {
    public static void main(String[] args) {
        System.out.println("enter the value of a and b");
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=a+b;
        System.out.println("addition= "+c);
        sc.close();
      

    }
}
