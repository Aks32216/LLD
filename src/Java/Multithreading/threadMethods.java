package Java.Multithreading;


/*

sleep(ms) -> sleep the thread for x seconds. it will move to TIMED_WAITING. does not release lock
join() -> waits for the thread to finish
isAlive() -> tell whether a thread is alive or not. start->terminate alive else dead

*/

public class threadMethods {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("==== sleep() ====");
        System.out.println("Main Thread");

        Thread.sleep(2000);

        System.out.println("Main thread Ends");

        System.out.println("===== join() ====");

        System.out.println("main thread starts");

        Thread t1=new Thread(()->{
            try {
                Thread.sleep(2000);
            } catch (InterruptedException ie){

            }
            System.out.println("Thread 0 starts");
        });

        t1.start();
        t1.join();

        System.out.println("main thread ends");

        System.out.println("=== isAlive() ===");

        Thread t2=new Thread(()->{
            try{
                Thread.sleep(2000);
            } catch (InterruptedException e) {
            }
        });
        System.out.println(t2.isAlive());
        t2.start();
        System.out.println(t2.isAlive());
        Thread.sleep(3000);
        System.out.println(t2.isAlive());
    }
}
