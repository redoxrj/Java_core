import java.util.*;
import java.util.stream.Collectors;

public class _08_Collectors {
    public static void main(String[] args) {
        //Collectors is a utility class just like Arrays and Collection
        //provides a set of methods to create common collectors

        List<String> name = Arrays.asList("ram","bob","alex","bob");

        //1 Collecting to a List
        //.collect(Collectors.toList())

        //2 Collecting to a Set --> for unique elemenets only
        //.collect(Collectors.toSet())

        //3 Collecting to any(specific) Collection type like List, Set, etc.—not Map.
//      ArrayDeque<String> specificCollectionType=  name.stream().collect(Collectors.toCollection(()->new ArrayDeque<>()));
//        PriorityQueue<String> specificCollectionType=  name.stream().collect(Collectors.toCollection(()->new PriorityQueue<>()));

        //4 Joining Strings
       String joinedNames= name.stream()
                .collect(Collectors.joining(","));
        System.out.println(joinedNames);
    }
}
