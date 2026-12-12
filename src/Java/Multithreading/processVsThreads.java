package Java.Multithreading;

public class processVsThreads {

    static int sharedCounter=0;

    public static void main(String[] args) throws InterruptedException {
        System.out.println("Running On: "+Thread.currentThread().getName());

        Thread worker = new Thread(()->{
            String localVar="Only on worker's stack";
            sharedCounter++;
            System.out.println("Worker Thread: "+Thread.currentThread().getName());
            System.out.println(" "+localVar);
        });

        worker.start();
        System.out.println("Shared COunter = "+sharedCounter);
        worker.join();
        System.out.println("Shared COunter = "+sharedCounter);
    }
}
