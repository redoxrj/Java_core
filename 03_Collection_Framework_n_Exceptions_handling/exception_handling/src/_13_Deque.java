import java.util.ArrayDeque;

public class _13_Deque {
    public static void main(String[] args) {
        //Deque is doubly ended queue interface
        // it extends Queue interface
        // both sides(rear and front) we can add/remove elements(perform operations) so helpful in slding window questions

        //ArrayDeque class is a direct implementation of Deque interface

        ArrayDeque<Integer> dq =  new ArrayDeque<>();

        dq.offer(10); // default queue method that add at rear side
        dq.offerLast(20);
        dq.offerFirst(12);
        System.out.println(dq); // should be [12,10,20]

        System.out.println(dq.peekLast());

        dq.poll(); // default queue method that remove from front side
        dq.pollLast();
        System.out.println(dq); // [10]
    }
}
