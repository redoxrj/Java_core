package _01_Thread_basics;

public class _02_z_Deamon_Threads extends Thread {
    @Override
    public void run(){
        int i=0;
        while(i<5){
            System.out.println("helloe world");
            i++;
        }
    }
    public static void main(String[] args) {
        System.out.println("main thread startting");
        _02_z_Deamon_Threads t1 = new _02_z_Deamon_Threads();
        _02_z_Deamon_Threads t2 = new _02_z_Deamon_Threads();
        t1.setDaemon(true);
        t1.start();
        t2.start();
        System.out.println("main thread end");

        //NOTE : there r 2 types of threads : USER thread and Daemon thread ,jvm simple run/exec daemon thread only and only until if there is main or any user thread is running otherwise stop the daemon thread irresspective of it's done or not as daemon thread runs in background like jvm's garbage collcetor.


    }
}
