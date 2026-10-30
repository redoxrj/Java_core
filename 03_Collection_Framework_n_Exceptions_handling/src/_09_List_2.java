import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class _09_List_2 {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();

        list.add("Mango");
        list.add("Guava");
        list.add("Apple");
        list.add("kela");

        System.out.println(list);

        //1 . classic for loop to iterrate a List
//        for(int i=0;i<list.size();i++){
//            System.out.println(list.get(i));
//        }

        //2. for each loop -- BEST
//        for(String e : list){
//            System.out.println(e);
//        }

        //3. iterator method of collection interface
//        Iterator<String> fruit = list.iterator();
//        while (fruit.hasNext()){ // points at startting of list ,if list hasNext element print that next Element (list.next())
//            System.out.println(fruit.next());
//        }
        //4. listIterator method of List interface
//        Iterator<String> fruit = list.listIterator();
//        while (fruit.hasNext()){
//            System.out.println(fruit.next());
//        }

        List<String> smallSubList =  list.subList(1,3); //(inclusive,exlusive)
        System.out.println(smallSubList);

        // How ArrayList works?
        // ArrayList internally implements array itself, suppose of 10 size in startting then after a threhold capcaity(say 0.75) it creates a new List of more size using a formula* (resize ), copies all elemets from  previos ArrayList and paste in newly created ArrayList with more size.

    }
}
