package _04_Fairness_Locking;

public class main {
    public static void main(String[] args) {
        Fairness_lock fairnessLock =new Fairness_lock();

        Runnable task =()->fairnessLock.accessLock();

        Thread t1 = new Thread(task,"t1");
        Thread t2 = new Thread(task,"t2");
        Thread t3 = new Thread(task,"t3");

        t1.start();
        t2.start();
        t3.start();
    }
}
