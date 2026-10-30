package _05_Read_Write_Lock;

public class main {
    public static void main(String[] args) throws InterruptedException {
        ReadWriteCounter readWriteCounter = new ReadWriteCounter();

        Runnable task1 =()->{
            for(int i=0;i<10;i++){
                readWriteCounter.incrementCounter();
                System.out.println(Thread.currentThread().getName()+" incremented");
            }
        };

        Runnable task2 =()->{
            for(int i=0;i<10;i++){
                System.out.println(Thread.currentThread().getName()+" read : " + readWriteCounter.getCounter());

            }
        };

        Thread t1 = new Thread(task1,"t1"); // t1 is writing
        Thread t2 = new Thread(task2,"t2"); //t2 and t3
        Thread t3 = new Thread(task2,"t3"); // reading the same counter(shared resource)

        t1.start();
        t2.start();
        t3.start();

        t1.join();
        t2.join();
        t3.join();

        System.out.println("done from main");

    }
}
