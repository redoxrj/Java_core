import java.util.List;
import java.util.Stack;

public class _11_Stack {
    public static void main(String[] args) {
        // Stack is also a class ,i.e implementaion of List interface
        // Last IN FIRST OUT(LIFO) ,eg-putting plates in a box
//        List<Integer> list =  new Stack<>();
        Stack<Integer> list =  new Stack<>();
        list.push(10);
        list.push(20);
        list.push(15);

       list.pop(); // pop the last element(as it it is on the top in the stack data structure) ,returns the just poppeed out elemeent
        System.out.println(list);
        System.out.println(list.peek()); //see the curent elemet at the top/peek
        System.out.println(list.empty());
        System.out.println(list.isEmpty());
  //Stack does not implement List directly, while ArrayList does as
        //actually Stack extends Vector who directly implements List.
        // do so technically Stack is a List but conceptually a Stack is not a List coz A stack should only allow: push(),pop() and peek()
//Although Stack indirectly implements List via Vector, it’s a legacy class and violates stack discipline when used as a List. Java recommends using Deque instead
        list.add(1,6); // also valid but That defeats the purpose of a stack(LIFO) coz  Stack is meant to be used as Stack, not as List.
        System.out.println(list);

        /* BEST way to use Stack using ArrayDeque as using Stack class is slow as Stack class extends Vector(which is thread safe,sync. lock evrery thread hence slow)
        Deque<Integer> stack = new ArrayDeque<>(); // methods hmesha left side wali class ke miltey hai,Deque in this case
        stack.push(10);
        stack.push(20);
        stack.push(15);

        System.out.println(stack.pop()); // 15



         */
    }
}
