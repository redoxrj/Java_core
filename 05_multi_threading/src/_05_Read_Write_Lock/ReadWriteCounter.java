package _05_Read_Write_Lock;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class ReadWriteCounter {
    private int counter =0;
    private final ReadWriteLock readWriteLock = new ReentrantReadWriteLock(true);//now fair lock ,no writer starvation more better
    private final Lock readLock = readWriteLock.readLock();
    private final Lock writeLock = readWriteLock.writeLock();

    public int getCounter(){
        readLock.lock();
        try{
            return counter;
        }
//        catch (Exception e){
//            Thread.currentThread().interrupt();
//        }
        finally {
            readLock.unlock();
        }
    }

    public void incrementCounter(){
        writeLock.lock();
        try{
            Thread.sleep(50);
//            counter++;
        }
        catch (Exception e){
            Thread.currentThread().interrupt();
        }
        finally {
            writeLock.unlock();
        }
    }


}

//NOTE :
/*
If multiple threads: read + write at the same time and without control
we get : inconsistent data,race conditions,unpredictable output

for this solution:
Instead of using a normal lock (ReentrantLock), you used: ReadWriteLock
-->This gives you two types of locks:
1. Read Lock -->Multiple threads can read simultaneously(no issue) condition provided no write operation is ongoing on that shared resource by any thread(Will wait if writer is active)
No blocking between readers threads

2. Write Lock-->Only ONE thread can write at a time
Blocks:other writers ❌ ,ALL readers ❌

🚫 With normal lock: Only 1 thread allowed (read OR write),Very slow for read-heavy systems
✅ With ReadWriteLock: Many readers at same time ✔,Writers still safe ✔
his improves performance massively when : reads >> writes (which is common in real apps)

 */