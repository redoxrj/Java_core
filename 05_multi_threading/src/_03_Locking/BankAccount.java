package _03_Locking;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class BankAccount {
    private int balance =1000;
    private final Lock lock = new ReentrantLock(); //ReentrantLock class implements  Lock interface

    //synchronized keyword se intrinsic lock lag jaata(automatics in-built) objects par
//    public synchronized void withraw(int amount){
    public  void withraw(int amount)  {
        System.out.println("attempting to withraw amount : "+amount+" from balance : "+balance +" current thread : "+Thread.currentThread().getName());

//        //Using in-built lock for objects using synchronized keyword
//        try {
//            Thread.sleep(5000); //say any expensive db operation
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        }
//        if (balance >= amount) {
//            balance -= amount;
//            System.out.println("Withdraw success | Remaining balance: " + balance);
//        } else {
//            System.out.println("Insufficient balance!");
//        }

        //Using manaul Lock for objects(for more control and more exception handling) ,more better
        //lock.lock() is just like synchronized will keep waiting no useful
//        if(lock.tryLock()){ // instantly checks if it's(lock on the shared object resource) free then returns true else false
        try {
            if(lock.tryLock(1000, TimeUnit.MILLISECONDS)){ // wait for 1s then check if it's(lock) free/avialbale to acquire
                System.out.println(Thread.currentThread().getName()+ "proceeding with the withrwal");

                try {
                    Thread.sleep(3000);

                    if (balance >= amount) {
                        balance -= amount;
                        System.out.println("Withdraw success | Remaining balance: " + balance);
                    } else {
                        System.out.println("Insufficient balance!");
                    }
                } catch (Exception e) {
//                    throw new RuntimeException(e);
                    Thread.currentThread().interrupt(); // manually restoring it's state-->good practice for cleanup code later on
                }
                finally {
                    lock.unlock(); //free up the resource
                }

            }
            else{
                System.out.println(Thread.currentThread().getName()+ " could not acquire lock at the moment will try later");
                // ab koi thread wait ni krega indefinetly in case mein just limited time else skip
                // eg -t1 taking 3 sec but t2 just waited 1s but since it found after 1s it's still not free skip it(will try later).
                // which means t2 thread chala tha lekin lock acquire ni kar paay within specified time.
            }
        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
            Thread.currentThread().interrupt();
        }

        if(Thread.currentThread().isInterrupted()){
            System.out.println("thread : "+Thread.currentThread().getName() +" is interrupted");
        }

    }
    public int getBalance(){
        return balance;
    }
}
