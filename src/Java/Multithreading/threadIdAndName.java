package Java.Multithreading;

public class threadIdAndName {
    public static void main(String[] args) throws InterruptedException {
        System.out.println(Thread.currentThread().getName()+" "+Thread.currentThread().threadId());

        Thread worker=new Thread(()->{
            System.out.println("Worker: "+Thread.currentThread().getName()+" "+Thread.currentThread().threadId());
        });
        worker.start();

        Thread even=new Thread(()->{
            for(int i=1;i<=100;++i){
                if(i%2==0){
                    System.out.println("Even: "+i);
                }
            }
        });


        Thread odd=new Thread(()->{
            for(int i=1;i<=100;++i){
                if(i%2!=0){
                    System.out.println("Odd: "+i);
                }
            }
        });

        even.start();
        odd.start();
    }
}
