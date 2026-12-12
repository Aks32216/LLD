package Java.Multithreading;


// way 1: extend Thread class. Not preffered as it used single inheritance for java
class MyThread extends Thread{
    @Override
    public void run() {
        System.out.println("Running thread");
    }
}

// way 2: implement Runnable interface. prferered as provides functional interface, reusability
class MyRunnable implements Runnable{
    @Override
    public void run() {
        System.out.println("Running Thread");
    }
}

public class threads {
    public static void main(String[] args) {
        // running MyThread
        MyThread myThread=new MyThread();
        myThread.start();

        // running MyRunnable
        Thread thread=new Thread(new MyRunnable());
        thread.start();

        // running with lambdas
        Thread thread1=new Thread(()->{
            System.out.println("Running Thread");
        });
        thread1.start();
    }
}
