class Thraed_1 extends Thread{
    public void run(){
        String name=Thread.currentThread().getName();
        System.out.println(name +"with priority " + getPriority() );
    
    }

}
public class threadPriority {
    public static void main(String[] args) {
        Thraed_1 t1=new Thraed_1();
        Thraed_1 t2=new Thraed_1();
        Thraed_1 t3=new Thraed_1();

        t1.setName("Archana ");
        t2.setName("Archu ");
        t3.setName("ARCHA ");

        t1.setPriority(7);
        t2.setPriority(8);
        t3.setPriority(9);

        t1.start();
        t2.start();
        t3.start();
    }
}
