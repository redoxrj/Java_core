package _04_Fairness_Locking;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Fairness_lock {
    // // NON-FAIR (default)
    private final Lock lock = new ReentrantLock(true); // now this is FAIR lock every thread will get chance to execute no matter what but one at a time

    public void accessLock(){
        lock.lock();
        try {
            System.out.println("thread  : "+Thread.currentThread().getName() +" is acuiquired the lock");
            Thread.sleep(2000);

        }
        catch (Exception e){
            Thread.currentThread().interrupt();

        }
        finally {
            System.out.println("thread  : "+Thread.currentThread().getName() +" is released the lock");
            lock.unlock();

        }
    }
}

//NOTE :
/*
1. Non-Fair Lock (default):
Threads can “jump the queue”
A thread requesting the lock can acquire it immediately if it's free, even if others are waiting
Higher performance ⚡
But can cause thread starvation in rare cases

eg-t1 → t2 → t3 waiting
Lock released
t3 might grab it before t2 ❌ (no FIFO/queue order)

2. Fair Lock
Threads acquire lock in FIFO order (first-come-first-serve)
No thread jumping
Predictable execution
Slightly slower performance due to queue management

eg-t1 → t2 → t3 waiting
Lock released
t2 will get it next
//Fairness applies only to lock acquisition, NOT thread scheduling(OS+jvm thread scheduler can still behave unpredictably).
//Fair ≠ perfectly sequential always

//"Non-fair locks are preferred in most cases due to better throughput, but fair locks are useful when starvation must be avoided and order matters."


 */
