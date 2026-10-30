package _01_Thread_basics;

public class _01_z_MyThread extends Thread{

    @Override
    public void run(){
        System.out.println("run method work done globally instantly");

        try {
            Thread.sleep(5000); //here Thread means t1 wala thread not main
            System.out.println("run method work done in try after 5 secs");

        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("hello");

        System.out.println(Thread.currentThread().getName()); //main
        System.out.println(Thread.currentThread().getState()); //RUNNABLE

        _01_z_MyThread t1 = new _01_z_MyThread(); //User thread(created by us)
        System.out.println(t1.getName()); //Thread-0
        System.out.println(t1.getState()); //NEW
        t1.start(); //whatever code in the run method will print/execute only after current main Thread all code done before Thread.sleep() method or main Thread goes into sleep for sometime
        System.out.println(t1.getState()); //RUNNABLE

        //NOTE : RUNNABLE means either ready to run or running/executing currently(RUNNING state never get printed as also not defined in built-in enum states of a thread in java)
        System.out.println("------------------------------");
        try {
            System.out.println(t1.getState());
            Thread.sleep(3000); // now main thread(of main method will stop for 3 seconds this way another thread t1 start exec )
            System.out.println("main thread awake again after 3 sec");
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("main thread awake again after 3+ sec");
        System.out.println(t1.getState()); //TIMED_WAITING
        System.out.println(Thread.currentThread().getState());//RUNNABLE
        t1.join(); // the control below this line will only go after t1 is completely executed(main thread waiting to finish t1 thread competly)
        System.out.println(t1.getState()); //TERMINATED
        System.out.println("last line in main method/thread");




    }
}
