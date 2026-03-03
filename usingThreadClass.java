/* 
class D extends Thread{
    public void run(){
        int i;
        try {
            for(i=0;i<5;i++){
                System.out.println("subthread"+ i);
                Thread.sleep(1000);
            }
        } catch (InterruptedException e) {
            System.out.println("Thread interrupted exception");
        }
    }
}
public class usingThreadClass {
    public static void main(String[] args) throws InterruptedException {
        D t= new D();
        int i;
        t.start();
        for(i=0;i<5;i++){
            System.out.println("main thread" + i);
            Thread.sleep(1000);
        }
    }
}
*/

 
class A implements Runnable{
    public void run(){
        try{
            for(int i=1;1<3;i++){
                System.out.println("Child thread "+i);
            }
        }
    
        catch(Exception e){
            System.out.println("thread interrupted exception");
        }  
    }
}
public class usingThreadClass{
    public static void main(String[] args) {
        Thread t = new Thread(new A());
        t.start();
        for(int i=1; i<3; i++){
            System.out.println("Main thread "+i);
        }
    }
}

