import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class _05_stream_termination_operations {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(2,3,1,4,2,3,5,2);
        List<Integer> list2 = Arrays.asList(1,2,3);

        //1 .collect()
        System.out.println(list.stream().collect(Collectors.toList()));
        System.out.println(list.stream().collect(Collectors.toSet()));
        //Note : as per above, operation method(s) is optional when dealing with stream but termination operation(single only) is mandatory.

        //2 .forEach()
        list.stream().forEach((x)-> System.out.println(x));
        System.out.println("------------------");

        //3 .reduce() --> combines elements to produce a single result
        // .reduce() uses BinaryOperator internally that means BiFunction
        // similar to js .reduce() method that uses accumulator and resultant
        Optional<Integer> optionalInteger = list2.stream().reduce((x,y)->x+y); //Returns Optional because stream might be empty
        //OR more better
        Integer result =list2.stream().reduce(1,(x,y)->x+y);
        System.out.println(optionalInteger); //Optional[6]
        System.out.println(optionalInteger.get());
        System.out.println(result);

        //4 .count()

        //5 .anyMatch(),.allMatch(),.noneMatch() --> these are short circuit methods/operations means as soon they find a match(something) they stop processing rest of elements so optimized.

        boolean isAnyElementEven=list2.stream().anyMatch((x)->x%2==0);
        System.out.println(isAnyElementEven);

        boolean isAllElementEven=list2.stream().allMatch((x)->x%2==0);
        System.out.println(isAllElementEven);

        boolean isNoneElementEven=list2.stream().noneMatch((x)->x%2==0);
        System.out.println(isNoneElementEven);

        //6 .findFirst(),.findAny() -->also short circuit methods/operations
        System.out.println(list2.stream().findFirst().get());
        System.out.println(list2.stream().findAny().get()); //any random


        //example :  count occurecses of a character in a word without using for loop in sentence/String
        String sentence ="hello world"; // of l-->3

        Stream<Integer> stream= sentence.chars().boxed(); //.chars().boxed() returns Int stream,Asici value code in this case coz string/charcaters involved
//        System.out.println(stream.toList()); //ascii-values printed as exp.
        System.out.println(sentence.chars().boxed().filter((x)->x=='l').count());

        System.out.println("----------------");

        //stateful and stateless operations
        //stateless --> operations like .map() it doesnot care other elements keeping focus on current only and only one element.
        //stateful -->operations like .sorted() it cares and consideration of all elements keep on focus on all elemeents for operation.

        List<String> names = Arrays.asList("raju","shyaam","yoyo");
        Stream<String> namesStream =names.stream();
//        System.out.println(namesStream);
        namesStream.forEach((element)-> System.out.println(element));

//        System.out.println(namesStream.map((str)->str.toUpperCase()).toList()); // wont' work (IllegalStateException: stream has already been operated upon or closed)
        //Stream cannot be reused after a terminal operation has been called(.forEach in our above example), so after that any operational method/terminal operation wont't work on the same stream utla code phatt jayega execption aajeyga

        //7
        List<Integer> numsList =Arrays.asList(1,2,3,4,5,6,7,8);
        // in parallelStream using .forEach gives random order of elements
//        numsList.parallelStream()
//                .forEach((element)-> System.out.println(element));
        // that's why use .forEachOrdered() in  case of parallelStream
        numsList.parallelStream()
                .forEachOrdered((ele)-> System.out.println(ele));



    }
}
