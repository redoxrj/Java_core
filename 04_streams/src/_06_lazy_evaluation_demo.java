import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class _06_lazy_evaluation_demo {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1,2,3);

        Stream stream =list.stream().filter((x)->{
            System.out.println("filterting : "+x); // print second
            return x%2==0;
        });
        System.out.println("Now starting terminal operation"); //print first
        System.out.println(stream.toList());
        System.out.println(" terminal operation done"); // print third

    }
}
