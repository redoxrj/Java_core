package _02_Synchronization;

public class MyThread extends Thread {
    Counter counter; //Instance variable (object reference)
    public MyThread(Counter counter){ //counter→ passed from main
        this.counter=counter;//Assigns the passed object(parameter) to instance variable ,Now MyThread also points to SAME object
    }

    @Override
    public void run(){
        for(int i=0;i<1000;i++){
            counter.setCounter(); //Modifies the SAME passed object in heap
            //Thread modifies → same object changes in Heap → Main sees updated value
            //There is NO separate instance,Both are pointing to SAME instance
        }
//        System.out.println(counter);//OR counter.toString() -->ClassName@hashcode,Since object is same → hashcode same → output same

    }
}

//NOTE :Objects live in HEAP,Variables store REFERENCES to them,Multiple variables can point to SAME object
//Only one Counter object is created in Main
//Same reference(of that only object) is passed to multiple threads
//Threads modify shared object → changes visible everywhere
//Java passes reference by value, not object copy
