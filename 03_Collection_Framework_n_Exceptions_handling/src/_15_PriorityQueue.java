import java.util.PriorityQueue;
import java.util.Queue;

public class _15_PriorityQueue {
    public static void main(String[] args) {
        // PriorityQueue is a queue where elements are processed based on priority, not insertion order.
        // PriorityQueue class implements Queue interface that ultimatly extends Collection interface.

//        Queue<Integer> pq = new PriorityQueue<>(); // default natural ordering(Min-Heap behavior)
        Queue<Integer> pq = new PriorityQueue<>((a,b)->(b-a)); // customized ordering using cutomzied comparator[lambda expression]
        // curenlty now big int are priority(descending),so they will add(descending)/remove first (Max-Heap behavior)

        //Queue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder()); //for  Max-Heap (reverse priority) ,in-built method above
        // also we can have n number of customized desired comparators we can make as per our need using lamda expression

        pq.offer(10);
        pq.offer(5);
        pq.offer(30);
        pq.offer(20);
        pq.offer(10);


        System.out.println(pq); // elements are already pre-sorted in PriorityQueue based on default natural priority in primitve data types
        // defualt : in case of Integers small int are the first priority(ascending) while in String the priority is Dictionary wise(ascending)

        System.out.println(pq.poll());
        System.out.println(pq);
        System.out.println(pq.poll());
        System.out.println(pq);
        System.out.println(pq.poll());
        System.out.println(pq); // lastly 5 remain only
    }
}
