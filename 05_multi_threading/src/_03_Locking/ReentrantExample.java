package _03_Locking;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class ReentrantExample {
    private final Lock lock = new ReentrantLock();

    public void outerMethod(){
        lock.lock();
        try{
            System.out.println("outer method start");
            innerMethod(); // this kind of situation where two or more resources waiting for each other to finish/depend on each other to finish so that it can finish itself that's called deadlock situation
            //ReentrantLock prevents this situation as same thread(main thread here) can re-aquire same lock  and unlock the lock keeping the equation total no./count of lock ==(must be equal to) total no./count of unlock
            // if the equation not equals , exception will occur in code (IllegalMonitorStateException)

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        finally {
            lock.unlock();

        }

    }

    public void innerMethod(){
        lock.lock();
        try{
            System.out.println("inner method start");

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        finally {
            lock.unlock();
//            lock.unlock();


        }

    }

    public static void main(String[] args) {

        ReentrantExample reentrantExample = new ReentrantExample();
        reentrantExample.outerMethod();

    }
}
