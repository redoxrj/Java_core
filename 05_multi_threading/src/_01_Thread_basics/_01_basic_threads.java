package _01_Thread_basics;

public class _01_basic_threads {
    public static void main(String[] args) { //main method-->main thread
//        System.out.println("hrleeoe");
        _01_World world = new _01_World();//1.NEW state(created but not started)
        world.start(); //start() -->creates new thread and then calls run() ,2.RUNNABLE state(becomes runnable,ready to run waiting for cpu time)
        //3.RUNNING state(when it is executing i.e code inside run method)
        //4.BLOCKED/WAITING state(when a thread is waiting for a resource or waiting for another thread to perform an action)
        //5.TERMINATED state(when a thread finished executing)
        //[All above 5 stages are lifecycle of a thread]

//        Thread t1 = new Thread(world); //Thread class ke constr. mein ye daaldo
//        t1.start();


        for(;;){
            System.out.println(Thread.currentThread().getName());
//            System.out.println("hello");

        }

        //NOTE : both thread will work(print) randomly both are working at indepdemently and concurrentely
    }
}
