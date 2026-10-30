package _02_Synchronization;

public class Main {
    public static void main(String[] args) throws InterruptedException {

        Counter counter = new Counter(); //Only ONE object is created // as java provides default constructor for any class in which constructor is not defined explicitly (Java no longer provides the default constructor once you define your own constructor for that class)


        //passing the same reference to both threads ,Java passes object references by value
        //You are NOT passing the object,You are passing a copy of reference(SAME object)-->that is passing object memory refrence/address(key of a locker) that will lead to modification if someone changes it
        MyThread t1 = new MyThread(counter);
        MyThread t2 = new MyThread(counter);
        // here above two threads(multiple threads) sharing common shared object/resource/object,so if no synchronization is handled this will be called as race condition
        // some data lost in update condition(incorrect result) since threads are working concurrently with the same shared object , no surity of expected result

        t1.start();
        t2.start();

        t1.join(); // wait for both the threads
        t2.join(); // to finish executing completely

//        System.out.println(counter);
        System.out.println(counter.getCounter());



    }
}
