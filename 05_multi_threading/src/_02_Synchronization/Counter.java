package _02_Synchronization;

public class Counter {
    private int counter=0; //private field

    //a private field counter has getter method
    public int getCounter(){
        return counter;
    }

    //and simple setter method
    public synchronized void setCounter(){ //synchronized method
        // OR can use synchronized block for desired chunks of a normal method
        synchronized(this){ // this means agar ek instance(object) h jispe setCounter method call ho rha h,agar usko mutiple thread access kar rhein hai toh usko ek baar mein ek hi thread access kar paayega --> so if mutiple objects hai counter ke dono ki kahana independlty sync. way mein chlegi --> kind of lock for one method for one thread at a time
        counter++;
        }
        //NOTE : since yha par same resource access or modify kiye jaare hai b/w two or mutiple threads this area/block of code is called critical section
        //this all process where race condition is handled by using synchronized keyword so ek thread hi access kar sakta hai critical section ko ek baar mein ,this is called mutual exclusion. (mutiple threads ek hi baar mein access na kar lein crital section ko)
    }
    //synchronized keyword is important bcoz agar two or more threads are working concurrently with same method and object make sure it gets synchronized so one thread can use the method at one time while other thread(s) will wait for it's baari this means no data sync will be lost.
}
