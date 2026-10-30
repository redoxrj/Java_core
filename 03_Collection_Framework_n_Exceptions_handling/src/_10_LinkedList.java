import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class _10_LinkedList {
    public static void main(String[] args) {
        // in ArrayList/Array, elements are always present in contigous/sequence manner/contigous address location
        // but in LinkedList in java is actuallly a doubly LinkedList, representing scattered nodes at random menory location but each  a node connecting thrhough each other though links(Prev and Next) --> each node contains Prev(adress of previos element),Element,Next(adress of next element).
        // null at 0th(first node) Prev and null at nth(last node) Next

        List<Integer> list =  new LinkedList<>();
        System.out.println(list);
    }
}
