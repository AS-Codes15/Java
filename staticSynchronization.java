class Bank extends Thread{
    static int balance=5000;
    static int withdraw;
    Bank(int withdraw){
        Bank.withdraw=withdraw;
    }
    public static synchronized void withdraw(){                                                                       
        String name=Thread.currentThread().getName();
        if(withdraw<=balance){
            System.out.println(name + "successfully withdraw");
            balance=balance-withdraw;
        }
        else{
            System.out.println("insufficient balance");
        }
    }
    public void run(){
        withdraw();
    }
}
public class staticSynchronization {                        // will give only one lock to class Bank
    public static void main(String[] args) {
        Bank obj_1=new Bank(5000);
        Bank obj_2=new Bank(5000);

        Thread t1= new Thread(obj_1);
        Thread t2= new Thread(obj_1);

        Thread t3= new Thread(obj_2);
        Thread t4= new Thread(obj_2);

        t1.setName("user 1 ");
        t1.start();
        t2.setName("user 2 ");
        t2.start();

        t3.setName("user 3 ");
        t3.start();
        t4.setName("user 4 ");
        t4.start();
   }
}
