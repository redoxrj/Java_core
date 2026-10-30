package _01_Thread_basics;

public class _02_Thread_methods extends Thread {
    public _02_Thread_methods(String name){
        super(name); // so that we can custimize our Thread name that we create

    }

    @Override
    public void run(){
        System.out.println("run method running!");
        for(int i=0;i<5;i++){
//            try {
//                Thread.sleep(1000); //current Thread go to sleep
//            } catch (InterruptedException e) {
//                throw new RuntimeException(e);
//            }
            System.out.println(i +" with prirority : "+Thread.currentThread().getPriority() + " current thread name : " +Thread.currentThread().getName());
            Thread.yield(); // means requesting(hinting) jvm to give mauka to another thread(s) to execute as well
        }
    }
    public static void main(String[] args) throws InterruptedException {
        System.out.println("main method/thread start");
        _02_Thread_methods t1 = new _02_Thread_methods("t1 min priroty thread");
        System.out.println(t1.getName());
//        t1.setPriority(Thread.MIN_PRIORITY); //1
        _02_Thread_methods t2 = new _02_Thread_methods("t2 normal priroty thread");
//        t2.setPriority(Thread.NORM_PRIORITY); //5
        _02_Thread_methods t3 = new _02_Thread_methods("t3 max priroty thread");
        t3.setPriority(Thread.MAX_PRIORITY); //10 not guranteed will depend on OS and jvm which thread to execute first we can request only

        t1.start();
        t2.start();
//        t3.start();
//        t1.interrupt(); // t1 sleep kr rha tha usko .interrupt kar diya

        System.out.println("main method/thread end");//wil print above haha coz we did not main Thread into .sleep() or t1.join() yet
        t1.join(); //current Thread(main) will go only to below lines of code only till t1 thread done completely executing
        t2.join();
        t3.join();
        System.out.println("now main method/thread end at last actually");

    }
}

//NOTE : so methods of a Thread till now we have seen:
//1 run()
//2 .start()
//3 .sleep()
//4 .join()
//5 .setPriority()
//6 .interrupt()
//7 .yield()
//7 .setDeamon() --> (in next java file code)
