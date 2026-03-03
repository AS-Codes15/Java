// wait and notify

/* 
class sharedObject{
     boolean flag=false;
     synchronized void waiting(){
        while(! flag){
            try{
                wait();
             }
            catch (Exception e) {
               Thread.currentThread().interrupt();
            }
        }
        System.out.println("Flag changed");
     }   
     synchronized void changeFlag(){
        flag = true;
        notify();
     }
}
public class interthread {
    public static void main(String[] args) {
        sharedObject obj= new sharedObject();
        Thread t1= new Thread(()->obj.waiting());
        Thread t2= new Thread(()->obj.changeFlag());
        t1.start();
        t2.start();

    }
}
*/

class sharedObject{
    boolean flag=false;
    synchronized void waiting(){
       while(! flag){
           try{
               wait();
            }
           catch (Exception e) {
              Thread.currentThread().interrupt();
           }
       }
       System.out.println("Flag changed");
    }   
    synchronized void changeFlag(){
       flag = true;
       notifyAll();
    }
}

public class interthread {
    public static void main(String[] args) {
        sharedObject obj= new sharedObject();
        Thread t1= new Thread(()->obj.waiting());
        Thread t2= new Thread(()->obj.waiting());
        Thread t3= new Thread(()->obj.changeFlag());

        t1.start();
        t2.start();
        t3.start();

    }
}