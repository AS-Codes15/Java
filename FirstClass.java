import java.util.*;
public class FirstClass{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
       int button=sc.nextInt();
       switch (button) {
        case 1: System.out.println("hello");
        break;
        case 2: System.out.println("hey");
        break;
        case 3: System.out.println("namaste");
        break;
        default: System.out.println("wront button");
       }
        sc.close();
    }
}