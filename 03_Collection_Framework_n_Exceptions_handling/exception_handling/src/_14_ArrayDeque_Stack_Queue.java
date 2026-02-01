import java.util.ArrayDeque;

public class _14_ArrayDeque_Stack_Queue {
    public static void main(String[] args) {
        // ArrayDeque is very powerful and versatile as it can be used to create Stack and Queue and Deque(doubly endded queue) as ArrayDeque class implements Deque interface which ultimately extends Queue interface.

        //1. Stack(LIFO) data structure creation using ArrayDeque

        ArrayDeque<Integer> stack =  new ArrayDeque<>();

        stack.push(10);
        stack.push(20);
        stack.push(12); // last in(at top) but actully in first(front) queue wise

        System.out.println(stack); //12,20,10

        stack.pop(); //LIFO  ,removes from first
        System.out.println(stack); //20,10

        //2. Queue(FIFO) data structure creation using ArrayDeque
        ArrayDeque<Integer> q = new ArrayDeque<>();
        q.offer(2);
        q.offer(4);
        q.offer(3); //add at last(rear)

        System.out.println(q); //2,4,3
        q.poll(); // removes from front end ,FIFO
        System.out.println(q); //4,3

    }
}
