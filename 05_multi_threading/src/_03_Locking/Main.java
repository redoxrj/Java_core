package _03_Locking;

public class Main {
    public static void main(String[] args) throws InterruptedException {

                BankAccount bankAccount = new BankAccount();

//        //Using MyThread class that extends Thread
//        MyThread t1 = new MyThread(bankAccount,500,"t1");
//        MyThread t2 = new MyThread(bankAccount,500,"t2");

        //Now using Runnable interface
//        Runnable task =new Runnable() {
//            @Override
//            public void run() {
//                bankAccount.withraw(500);
//            }
//        };
        Runnable task =()->{ //anonyms func using lambda expression
            bankAccount.withraw(500);
        };
        Thread t1 = new Thread(task,"t1");
        Thread t2 = new Thread(task,"t2");


        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("done from main");

    }
}
