package Java.Multithreading;


class Counter{
    int count=0;

    synchronized void inc(){

        count++;
    }
}

public class synchronizedKeyword {
    public static void main(String[] args) throws InterruptedException {
        Counter c1=new Counter();

        Runnable operation=()->{
            for(int i=0;i<=1000000;++i){
                c1.inc();
            }
        };

        Thread t1=new Thread(operation);
        Thread t2=new Thread(operation);

        t1.start();
        t2.start();

        t1.join();
        t2.join();
        System.out.println(c1.count);
    }
}
