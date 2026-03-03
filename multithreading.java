/*
class A extends Thread{
    public void run(){
        System.out.println("This is a new thread");
    }
}

public class multithreading {
    public static void main(String[] args) {
        A t= new A();
        t.start();
    }
}
*/


class A implements Runnable{
    public void run(){
        System.out.println("This is a new thread");
    }
}

public class multithreading {
    public static void main(String[] args) {
        Thread t= new Thread(new A());
        t.start();
    }
}