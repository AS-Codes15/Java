import java.util.*;
class Shape{
    public void area(float a){
        float area=a*a;
        System.out.println("Area of square: "+ area);
    }
    public void arae(double a){
        double area=Math.PI*a*a;
        System.out.println("Area of circle: "+ area);
    }
    public void area(float l,float b){
        float area=l*b;
        System.out.println("Area of rectangle: "+ area);
    }
}

public class compileTimePolymorphism {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Shape sp=new Shape();
        System.out.println("enter your choice:");
        System.out.println("1 for square\n"+ "2 for circle\n" + "3 for rectangle\n" + "4 for exit");
        int ch=sc.nextInt();
        switch(ch){
            case 1:  System.out.println("enter dimension");
                     float d=sc.nextInt();
                     sp.area(d);
                     break;
            case 2:  System.out.println("enter dimension");
                      double r=sc.nextDouble();
                      sp.arae(r);
                      break;
            case 3:   System.out.println("enter dimension");  
                      float a=sc.nextFloat();
                      float b=sc.nextFloat();
                      sp.area(a,b);
            case 4:   System.exit(0);          
        }
        sc.close();
    }
}
