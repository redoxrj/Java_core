import java.util.ArrayList;
import java.util.List;

public class _08_List {
    public static void main(String[] args) {
        //java collection framework provides set of interfaces(List,Set,Queue) and classes(ArrayList,LinkedList etc.) to implement varioss data structures and algorithms.
        //1.List,2.Queue,3.Set, all these interfaces extends to Collection Interface and therefore conatains some methods which is later implemented by its coressponding classes(ArrayList,LinkedList etc.) to perform some opertaions on it.

        // List interface extends to Collection interface.
        //ArrayList,LinkedList,Stack and Vector all these(classes) are implementaion of List interface and it's methods.

        List<Integer> list =  new ArrayList<>(); // more flexible,future proof
        //“I want a vehicle (List), today it happens to be a car (ArrayList).
        //Tomorrow it could be a bike (LinkedList).”
//        ArrayList<Integer> list = new ArrayList<>();// working syntax but no future proof and not flexible
        //“I want only a car, forever.”

        list.add(10); // ArrayList is dynamic in size ,add whatver during run time, unlike classical Array where pre defined size is required runtime not allowed
        list.add(20); // push(add) to end always
        list.add(1); // List internally implements array itself
        System.out.println(list); //list.toString()

//        list.remove(1); //removes the element/object at nth index , this is a List interface method not Collection method
//        list.remove(Integer.valueOf(1)); //removes the actual element
//        System.out.println(list);

        List<Integer> list2 = new ArrayList<>();
        list2.add(1);
        list2.add(50);
        list2.add(60);
        System.out.println(list2);

//        list.addAll(list2); // type should be same,repeating/ overlapping objects/elements allowed ,O(n)
//        System.out.println(list);
//        list.removeAll(list2); // remove all those elements who are also present in list2(overlapping elements removal technique)
//        System.out.println(list);
//        list.retainAll(list2); // remove all those elements who are not present in list2( elements removal except overlapping)
//        System.out.println(list);

        Object[] arr = list.toArray(); //converting to an array of type object from  the list(ArrayList)
        System.out.println("arr " + arr);
        for(Object e:arr){ //for each elemnt of type Object in arr Array
            Integer temp = (Integer)e; // for calculation
            System.out.println(e);
        }
        System.out.println("size is " + list.size());
//        list.clear(); // empty all elements from the list,O(1)
        System.out.println(list.contains(20)); // true , time complexity : O(n) coz linear search ek ek krke
        list.add(1);
        System.out.println(list);
        // these all above methods are of general Collection interface not List Interface(it's child).
      // Even LinkedList contains all methods present in ArrayList as both concrete classes implements List interface so its' all mandatory methods.
        // below are exclusive methods for List Interface

        System.out.println(list.get(1));
//        System.out.println(list.get(155)); //IndexOutOfBoundsException
        System.out.println(list);
      list.set(1,15); //1st index/place pe 15 set/replace if ,kardo element afc
        System.out.println("list : "+list);
//        list.set(10,100); //IndexOutOfBoundsException(present hona vhayei wo index list mein tabhi kaam krega)
//        System.out.println(list);
        list.add(2,12); // add 12 elemet at index 2, jo actual index pe alreay element hoga wo right mein shift ho jaaygea(hence all elements in that right must have got index+1),O(n)
        System.out.println(list);
        System.out.println(list.indexOf(1)); // O(n) // first occurene from starting else not found then -1
         System.out.println(list.lastIndexOf(1)); // O(n) // last occurene from starting




    }
}
