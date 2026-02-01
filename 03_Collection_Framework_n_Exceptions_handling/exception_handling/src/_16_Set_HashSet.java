import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class _16_Set_HashSet {
    public static void main(String[] args) {
        // Till now
        // Collection -->1.List  2.Queue 3.Set (all child interfaces)
        // 1.List --> ArrayList,LinkedList ,Vector,Stack (all implemented classes)
        // 2.Queue --> LinkedList(Deque) ,ArrayDeque(Deque),PriorityQueue(Queue) (all implemented classes)

        //3.Set -->HashSet(imp.),LinkedHashSet,TreeSet,EnumSet (all implemented classes)

        // Set interface provides feature of mathematical set features in java.
        //Unlike List and Queue , Set cannot contain any duplicate items.
        // Set is a like a Random bag(random order), where no duplicate items cannot be entered,hence T.C -> O(1) {Constant time} for methods like add(),remove(),contains(){constant time operation methods}
        // Set is also used to reduce T.C for various problems :
        // O(n^2) -->O(n) ,O(n^3) -->O(n^2) {huge time optimization}

//        Set<Integer> set =  new HashSet<>(); // HashSet internally make unique hash of every element (this uniquness of each element ="stored randomness") leads to O(1) T.C for all operrations. HashSet(imp.)
//         Set<Integer> set =  new LinkedHashSet<>(); // uses LinkedList internally hence all elements are stored in order we give them to add(no concept of unique hash of items) hence except add method {O(1)} all operations have O(n) complexity.
         Set<Integer> set =  new TreeSet<>(); // uses Binary Search Tree(BST) internally hence all elements are stored in sorted order(in-order  traversal) we give them to add(no concept of unique hash of items) hence all operations have O(log n) complexity.

        set.add(10);
        set.add(10); // even though we tried to insert duplicates
        set.add(10); // but only one time a unique element will be inserted
        set.add(10);
        set.add(20);
        set.add(15);
        set.add(13);


        System.out.println(set);
        set.remove(10);
        System.out.println(set);
        System.out.println(set.contains(10));
    }
}
