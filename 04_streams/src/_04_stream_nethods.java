import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

public class _04_stream_nethods {
    public static void main(String[] args) {
        //Stream methods(Intermediate operations) :

        List<Integer> list= Arrays.asList(3,4,1,6,2,3);
        //1 .filter()

        //2 .map()

        //3 .sorted
        //list.stream().sorted() --> this part just returns another Stream
        //list.stream().sorted().toList() --> this returns another list
        System.out.println(list.stream().sorted().toList()); // natural sorting order
        // giving comparator in .sorted() for custom sorting
        System.out.println(list.stream().sorted((a,b)->b-a).toList());

        //4. .distinct() --> unique elements only behave like set
        System.out.println(list.stream().distinct().toList());
        System.out.println(list.stream().distinct().count()); //distinct count

        //5 .limit()
        System.out.println(Stream.iterate(1,(x)->x+1).limit(10).toList());

        //6 .skip() --> by default skip first given (n) elements
        System.out.println(Stream.iterate(1,(x)->x+1).skip(10).limit(10).toList());

        //7 .peek() --> operation method of consuming in-between
        System.out.println(Stream.iterate(1,(x)->x+1).limit(10).count());
        Stream.iterate(1,(x)->x+1).limit(10).peek((x)-> System.out.println(x)).count();

        System.out.println("-----------------------");

        //8 .toArray();
//        int[] arr = Stream.of(1,2,3,4).toArray(); // wrong coz Stream.of(1,2,3,4) is not an IntStream — it’s a Stream<Integer> (objects, not primitives).
        //Stream<Integer> deals with Integer{Non-primitive (Wrapper class)} objects while int[] is a primitive array
        Object[] arr = Stream.of(1,2,3,4).toArray();
        System.out.println(Arrays.toString(arr));

        //9 .min()/.max()

        System.out.println(Stream.of(1,3,5,2).max(Comparator.naturalOrder())); //Optional[5]  [returns Optional]
        System.out.println(Stream.of(1,3,5,2).max((o1,o2)->o2-o1)); //Optional[1]

        //10 .flatMap()
        //-->handle streams of collections,lists, or arrays where each element is itself a collection
        //Flatten nested sturctures(listes within lists) so that they can processed
        // Trasform and flatten elemenets at the same time.

        List<List<String>> listOfLists =Arrays.asList(
                Arrays.asList("apple","orange"),
                Arrays.asList("kiwi","papaya"),
                Arrays.asList("syhyam","raju")
        ); //2d-List
        //List<List<String>> → A list whose elements are themselves list of strings
        System.out.println(listOfLists);
        System.out.println(listOfLists.get(1).get(1));
       List<String> tranformedList= listOfLists.stream()
                .flatMap((listEle)->listEle.stream())
                .map((element)->element.toUpperCase())
                .toList();

        System.out.println(tranformedList);

        List<String> sentences = Arrays.asList(
                "hellow world",
                "java stram is goof",
                "i am the best"
        );
        System.out.println(sentences);
        List<String> anotherTrasnformedList=sentences
                .stream()
                .flatMap((sentence)->Arrays.stream(sentence.split(" ")))
                .map((elemeent)->elemeent.toUpperCase())
                .toList();
        System.out.println(anotherTrasnformedList);



    }
}
