import java.util.function.*;

public class _01_basics {
    public static void main(String[] args){
        System.out.println("Hello");
//        SumOperationClass c1 = new SumOperationClass();
//        System.out.println(c1.operation(4,5));
//        SubtractOperationClass c2 = new SubtractOperationClass();
//        System.out.println(c2.operation(4,5));
        // not ideal above way hence using lambda expressions for functional interfaces.
        //lambda expression is an anonyms func with no access modifier,no return type and no name
        //We are using Interface reference/variable(sum) ,i.e, MathOperation which is an interface(functional interface) here to hold an lamda expression.
        // this is called functional programmming(possible only due to lambda expressions which it itself came in java8 alongwith streams and Date & Time API)
        MathOperation sum = (a,b)->a+b;
        MathOperation substract = (a,b)->a-b;
        System.out.println(sum.operation(4,5));
        System.out.println(substract.operation(4,5));

        //Predicate || it is a functional interface that contains only 1 method test(Predicate ek condition hold krta h)
        // Predicate is used for Boolean conditioning holding like storing logic in a Varibale with the help of lamda expression.
        //Predicate is used to test a condition — it takes any type of single input and returns true or false.
        // lamda expression helps us to shorten the code and no if else thing.
        Predicate<Integer> isEven = (x->x%2==0);
        System.out.println(isEven.test(8));
        Predicate<String> isStringStartsWithA = (str->str.startsWith("a"));
        System.out.println(isStringStartsWithA.test("Animka"));

        Predicate<String> isStringEndsWithA = (str->str.endsWith("a"));
        Predicate<String> bothCond =isStringStartsWithA.and(isStringEndsWithA); //.and() like default methods always present in  Predicate methods.
        System.out.println(bothCond.test("animka"));
        System.out.println("--------------------------------");

        //Function <T,R> --> works for u(kuch kaam krta hai kuch lega or kuch dega)
        Function<Integer,Integer> doubleIt = (x->x+x);
        System.out.println(doubleIt.apply(5));

        Function<Integer,Integer> tripleIt = (x->x+x+x);
        System.out.println(doubleIt.andThen(tripleIt).apply(5));
        // compose method reverse the working direction in above if used
        // identity method is used for getting same value whatver passed input


        System.out.println("----------------------------");

        //Consumer --> kuch lega but kuch return ni dega just consume krega(print krega)
//        Consumer<Integer> justConsume = (x)-> System.out.println(x);
        Consumer<Integer> justConsume = x-> System.out.println(x);
        justConsume.accept(100);

        System.out.println("----------------------------");

        //Supplier --> lega kuch ni but dega kuch
        Supplier<String> getHelloWorld = ()->"Hello world";
        System.out.println(getHelloWorld.get()); // no other default methods in Supplier

        //Similarily we have BiPredicate,BiFunction,BiConsumer (all takes max 3 args 2 as input and max 1 as return value/ouput)
        //NOTE : UnaryOperator extends-->Function,BinaryOperator-->BiFunction


    }


}

// interface--> contains abstraction,conatains method's body but not methods' definition.
// all methods implicitly public and abstract.
interface MathOperation{
    int operation(int a ,int b);
// this interface is functional interface as it exactly constains 1 abstreact method.
}

//class SumOperationClass implements MathOperation{
//    @Override
//    public int operation(int a,int b){
//        return a+b;
//    }
//}
//
//class SubtractOperationClass implements MathOperation{
//    @Override
//    public int operation(int a,int b){
//        return a-b;
//    }
//}