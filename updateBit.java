import java.util.*;
public class updateBit {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in); 
        int operation=sc.nextInt();
        int n=5;
        int pos=1;
        int bitMask=1<<pos;
        
        if(operation==1)
        {
            int newNumber=bitMask | n;
            System.out.println(newNumber);
        }
        else{
            int newNumber=(~bitMask)&(n);
            System.out.println(newNumber);
        }
        sc.close();
    }
}
