 class a {
    public static void main(String[] args) {
        b ob1=new b();
        ob1.show();
        System.out.println(ob1.a);
    }
}
/**
 * Innera
 */
class b {
int a=5;
String b="ABC";
void show()
{
    System.out.println("result: "+a);
    System.out.println(b);
}
    
}
