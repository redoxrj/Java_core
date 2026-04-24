import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class _02_method_reference {
    public static void main(String[] args) {
        //Method reference(::)-->use method without invoking and in place of lambda expression

//        String[] args2 = {"Ram","Syaam","Ghnshyaam"};
//        for(String element:args2){
//            System.out.println(element);
//        }
        List<String> students = Arrays.asList("Ram","Syaam","Ghnshyaam");
        // this type of for loop(kind of for each loop) also works for List as well
//        for(String element :students ){
//            System.out.println(element);
//        }
//        students.forEach((x)-> System.out.println(x)); // using Consumer here that we learnt before in this real forEach method for List
        students.forEach(System.out::println);

        System.out.println("-------------------------------");

        //Constructor reference
        List<Integer> list = Arrays.asList(1,2,3);
//        System.out.println(list);
        // using .stream() we can convert any collection into stream and perform some operation with it and return back some result.
       List<Integer> doubleList= list.stream()
                .map((x)->x*2) //extends Function so kuch lega kuch dega
                .collect(Collectors.toList());
        System.out.println(doubleList);
        // this way we converted list to doubleList using .stream()

    }
}
