package Java.Multithreading;

class Temp{
    // instead of putting lock on entire class, create synchronized block
    Object lock1=new Object();
    Object lock2=new Object();


    void first(){
        synchronized (lock1){
            System.out.println(Thread.currentThread().getName()+" Is inside first");
            try{
                Thread.sleep(2000);
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }

            System.out.println(Thread.currentThread().getName()+" is exiting first block");
        }
    }

    void second(){
        synchronized (lock2){
            System.out.println(Thread.currentThread().getName()+" Is inside second");
            try{
                Thread.sleep(2000);
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }

            System.out.println(Thread.currentThread().getName()+" is exiting second block");
        }
    }
}

public class locks {


    public static void main(String[] args) throws InterruptedException {
        Temp temp=new Temp();
        Thread t1=new Thread(()->{
            temp.first();
        });
        Thread t2=new Thread(()->{
            temp.second();
        });

        t2.start();
        t1.start();
    }
}
