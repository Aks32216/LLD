package Java.Multithreading;

// not a good solution as output depends on order of execution of threads.
// canot use synchronized because it just assures that two threads are mutually excluded
//class Box{
//    Integer value;
//    Boolean flag;
//
//    void producer(int value){
//        this.value=value;
//        this.flag=true;
//        System.out.println("Producer produced: "+this.value);
//    }
//
//    void consumer(){
//        System.out.println("Consumer consumed: "+this.value);
//        this.value=null;
//        this.flag=false;
//    }
//}


// solution make the consumer consume only when we have value to consume, and producer to produce when only it can produce

class Box{
    Integer value;
    volatile Boolean flag=false;

    synchronized void producer(int value) throws InterruptedException{
        while(this.flag==true){
            this.wait();
        }
        this.value=value;
        this.flag=true;
        System.out.println("Producer produced: "+this.value);
        this.notify();
    }

    synchronized void consumer() throws InterruptedException{
        while (this.flag==false){
            this.wait();
        }
        System.out.println("Consumer consumed: "+this.value);
        this.value=null;
        this.flag=false;
        this.notify();
    }
}


public class InterThreadCommunication {
    public static void main(String[] args) {
        Box b1=new Box();

        Thread consumer=new Thread(()->{
            for(int i=0;i<=20;++i){
                try{
                    Thread.sleep(100);
                    b1.consumer();
                } catch (InterruptedException e) {

                }
            }
        });

        Thread producer=new Thread(()->{
            for(int i=0;i<=20;++i){
                try{
                    Thread.sleep(100);
                    b1.producer(i);
                } catch (InterruptedException e) {

                }
            }
        });

        producer.start();
        consumer.start();
    }
}
