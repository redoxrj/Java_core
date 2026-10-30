public class _14_FunctionalInterface {



    public static void main(String[] args) {

        // 1. classical anonymoous class example for interface
        FunctionalInterfaceYo obj1 = new  FunctionalInterfaceYo(){
            public void  functionalInterfaceYoMethod(){
                System.out.println("i am inside functionalInterfaceYoMethod/Anonymous class ");
            }
        };
//        obj1.functionalInterfaceYoMethod();


        // 2. better using lamabda expression for functional interface
        // bcoz ek hi method hai by default whi hoga F.interfca ke pass
        FunctionalInterfaceYo obj2 = () ->{
            System.out.println("i am inside functionalInterfaceMethod/lamda exppression");
        };
        // Obj1 and obj2 are equivalent with obj2 being short/consize
        obj2.functionalInterfaceYoMethod();

        //3. more exmpale
//        DoubleAge da = (int age) ->{
//            return 2*age;
//        };
        // OR
        DoubleAge da = ( age) -> 2*age; // just like js arrrow func
        System.out.println(da.doubleAge(10));

    }
}

// any interface that conatains actually one mthod is a FunctionalInterface .introduced in java8 ,allows use to use lamda expression to inititiate fucntional interface'only method and avoid using lengthy code for anonymous class implementation.
// lamda expression works only for FunctionalInterface

@FunctionalInterface
interface  FunctionalInterfaceYo{
    void functionalInterfaceYoMethod();
//    void functionalInterfaceYoMethod2(); // not allowed if this to be a FunctionalInterface // only 1 method allowed for an interface only then it will be eleigle to become a functional interface
}

interface DoubleAge{
     int doubleAge(int age);
}