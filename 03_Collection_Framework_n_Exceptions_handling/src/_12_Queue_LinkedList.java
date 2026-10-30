import java.util.LinkedList;
import java.util.Queue;

public class _12_Queue_LinkedList {
    public static void main(String[] args) {
        // Queue is another interface aside from List of java collection framework that provides functionlity of queue(FIFO)  data structure eg-metro tikcet line(queue)
        // Queue interface  extends Collection interface so it also must have basic method like add(),remove() ,size() etc.

        //LinkedList class implements both interfaces List and Queue(since a single class can implement mutiple interfaces at once) ,so it has properties of both combined.

        Queue<Integer> q = new LinkedList<>();
        q.offer(10);   // q.add(10) works same but can give error/Exception if the queue moemry size is full  while offer() does'nt. Both method adds from  rear/back
        q.offer(20);
        q.offer(12);

        System.out.println(q);
        q.poll(); // coresspndin.  to remove() method [Exception prone] ,returns the just removed element ,eleemnt will be removed from  the front unlike stack i.e from  top/back
        // retuns null in case of any intrnal eror or the queue is empty
//        System.out.println(q.poll());
        System.out.println(q.peek()); // to look/peek on the current element on the front present
        System.out.println(q);

        // to iterrate LinkedList implementing Queue
//        for(Integer e :q){ // the BEST method always anywhere
//            System.out.println(e);
//        }
        while (!q.isEmpty()){ // jab tak q bhra nhi hai
            System.out.println(q.poll()); // removed element print hota rhega
        }

    }
}
