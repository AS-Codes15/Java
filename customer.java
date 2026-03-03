class Bank extends Thread{
    int balance=5000;
    int withdraw;
    Bank(int withdraw){
        this.withdraw=withdraw;
    }
    public void run(){                                                // OR public synchronized void run                       
        String name=Thread.currentThread().getName();
        synchronized(this)                                           //synchronized block
        {
            if(withdraw<=balance){
               System.out.println(name + "successfully withdraw");
                balance=balance-withdraw;
            }
            else{
                System.out.println("insufficient balance");
            }
        }
    }
}
public class customer {
    public static void main(String[] args) {
        Bank obj_1=new Bank(5000);
        //Bank obj_2=new Bank(5000);

        Thread t1= new Thread(obj_1);
        Thread t2= new Thread(obj_1);

       /* Thread t3= new Thread(obj_2);
        Thread t4= new Thread(obj_2);*/

        t1.setName("user 1 ");
        t1.start();
        t2.setName("user 2 ");
        t2.start();

        /* t3.setName("user 3 ");
        t3.start();
        t4.setName("user 4 ");
        t4.start();
        */
    }
}