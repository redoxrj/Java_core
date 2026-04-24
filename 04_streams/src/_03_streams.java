import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class _03_streams {
    public static void main(String[] args) {
        //Stream feature came in java 8
        // it helps for data process(perform some operation and get back some result) on  java collections  in a functional programming and declarative manner
        //Stream is  a sequence of elements supporting functional and declarative programing
        // embraces functional programming
        // improves readability and maintainbility so less code less error
        //enable easy parallelism(helps in deal with multi-threading complexity)

        //How to use Stream?
        //Source(nums)->intermediate operations(.map()/.filter())->terminal operation(.collect()/.count()) [3-required steps process]
        // even .filter()/filtering won't work actually even if wrote/use a line above for example converted into another Stream until a terminal operation is written/used like .count()/.collect()/.toList().
//        Stream<String> anotherStream = sourceList.stream().filter((x)->x.startsWith("A")); // no filtering at this point actually until a terminal operation is used at later/last. {stream tab hi chalti hai actually mein jab terminal operation use kara jaata h usesey pehely java note krke rakh leta h ki haa filter lgaana hai}

        List<Integer> numsList = Arrays.asList(10,20,21,22);
        Stream<Integer> stream = numsList.stream();
        List<Integer> tripleFoldAndThenEvenNumsList = numsList.stream()
                .map((x)->x*3) //Function (to perform operation)
                .filter((x)->x%2==0) //Predicate (Boolean conditioning h)
                .collect(Collectors.toList());
        System.out.println(stream);
        System.out.println(tripleFoldAndThenEvenNumsList);
        // count and print even numbers(traditional for loop approach will be more lines of code to achieve same thing)
        System.out.println(numsList.stream().filter((x)->x%2==0).count()); //.count() is a method of Stream API that simply returns the number of elements present in the stream after all operations (like filter) are applied

        System.out.println("-----------------------------");

        //Creating Stream
        //1.from List
        List<Integer> list = Arrays.asList(1,2,3);
        Stream<Integer> stream1 = list.stream();
        System.out.println(stream1); //you’re just printing the object reference, not the elements.
        // to actually see the elememts in a stream can use stream1.forEach((x)->sout(x)) or stream1.toList()
//        stream1.forEach((x)-> System.out.println(x)); // working
//        System.out.println(stream1.collect(Collectors.toList())); //old way
//        System.out.println(stream1.toList());//Java 16+
//NOTE : A stream can be used only once:
//        stream1.forEach(System.out::println); // OK
//        stream1.forEach(System.out::println); // ❌ IllegalStateException


        //2.from Array
        String[] arr= {"A","B","C"};
        Stream<String> stream2 = Arrays.stream(arr);
        System.out.println(stream2);

        //3.Using Stream.of()
        Stream<Integer> stream3 = Stream.of(1,5,1);
        System.out.println(stream3);

        //4.Infinite Stream -> using .generate() or .iterate()
        Stream<Integer> stream4= Stream.generate(()->1);
        Stream<Integer> stream5= Stream.generate(()->1).limit(10);
        System.out.println(stream5.toList());

        Stream<Integer> stream6=Stream.iterate(1,(x)->x+1);
        Stream<Integer> stream7=Stream.iterate(1,(x)->x+1).limit(10);//seed is starting point then x is resultant
        System.out.println(stream6);
        System.out.println(stream7.toList());



    }
}
