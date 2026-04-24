import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Stream;

public class _07_Parallel_Stream {
    public static void main(String[] args) {
        // Parallel Stream is a type of Stream that enables parallel processing of elements
        // allowing mutiple threads to process parts of the Stream simultaneously
        //this can improve performance for large data sets
        //workload is distributed across mutiple threads

        List<Integer> list = Stream.iterate(1,(x)->x+1).limit(20000).toList();
//        System.out.println(list);

        //Method 1 : using traditional sequential Stream
        long startTime =System.currentTimeMillis();
        List<Integer> factorialList = list.stream()
                .map((x)->factorialCalculate(x))
                .toList();
        long endTime =System.currentTimeMillis();
        System.out.println("Total time taken in ms: "+ (endTime-startTime));

        //Method 2 : using Parallel Stream
         startTime =System.currentTimeMillis();
        List<Integer> factorialList2 = list.parallelStream()
                .map((x)->factorialCalculate(x))
                .toList();
         endTime =System.currentTimeMillis();
        System.out.println("Total time taken in  ms: "+ (endTime-startTime)); // hence .parallelStream() is more effective than .stream() for large data sets/CPU-intensive work where tasks are independent as it takes less time.

        //Cumulative Sum
        //[1,2,3,4,5] -->[1,3,6,10,15]
        List<Integer> list1 = Arrays.asList(1,2,3,4,5);
//        final int sum=0;
        //but varibale in lambda expression should only of type final,so that's why use AtomicInteger in case of lambda expressions:
        AtomicInteger sum =new AtomicInteger(0);
//        List<Integer> cumulativeList = list1.parallelStream() // incorrect answer if we use parallelStream() as elements are dependent for result
        List<Integer> cumulativeList = list1.stream() //correct using .stream()
                .map((x)->{
//                    int i=x+sum;
//                    sum=i;
//                    return i;
                    return sum.addAndGet(x);
                })
                .toList();
        System.out.println(cumulativeList);



    }
    //5-->1*2*3*4*5
    public static int factorialCalculate(int n){
        int result=1;
        for(int i=1;i<=n;i++){
            result=result*i;
        }
        return result;
    }


}


