package Java.Multithreading;

public class problemsWithMultithreading {

    static int unsafe=0;
    static int safe=0;


    static void incUnsafe(){
        unsafe++;
    }

    static synchronized void incSafe(){
        safe++;
    }

    public static void main(String[] args) throws InterruptedException {
        Runnable unsafeTask=()->{
            for(int i=0;i<100000;++i){
                incUnsafe();
            }
        };
        Runnable safeTask=()->{
            for(int i=0;i<100000;++i){
                incSafe();
            }
        };

        Thread t1=new Thread(unsafeTask);
        Thread t2=new Thread(unsafeTask);
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println(unsafe);

        Thread t3=new Thread(safeTask);
        Thread t4=new Thread(safeTask);
        t3.start();
        t4.start();
        t3.join();
        t4.join();
        System.out.println(safe);
    }
}
