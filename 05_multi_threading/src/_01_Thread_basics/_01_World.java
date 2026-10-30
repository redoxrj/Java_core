package _01_Thread_basics;

public class _01_World extends Thread {
//public class _01_._01_World implements Runnable {

    @Override
    public void run(){
        for(;;){
            System.out.println(Thread.currentThread().getName());
//            System.out.println("world");

        }
    }
}

//NOTE: when a class(say B) is already extends(extending) another class you cannot use like extends A,Thread as no mutiple class inheritance support in java this way only option left is by implementing Runnable interface as :
// class B extends A implement Runnable {} //also have to implement/override run method of Runnable interface
