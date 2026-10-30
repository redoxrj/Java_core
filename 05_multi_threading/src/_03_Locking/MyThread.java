package _03_Locking;

public class MyThread  extends Thread{
   int amount =0;
   BankAccount bankAccount;
    public MyThread(BankAccount bankAccount,int amount,String name){
        super(name);
        this.bankAccount=bankAccount;
        this.amount=amount;
    }

    @Override
    public void run(){
        bankAccount.withraw(amount);
    }
}
