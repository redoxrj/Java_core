public class _07_Generic_Methods {
    public static void main(String[] args) {
        // similar to generic class,we can create generic methods that can be used with any data type.
        printAnyType(4);
        printAnyType("rajaud");
        printAnyType(false);
        // so generics helps in way that we dont have to make method overloading ,i.e each method for all accepting data types
        _07_Generic_Methods gm = new _07_Generic_Methods();
//        System.out.println(gm.doublingNum("srrt")); // now not allowed(after doing <V extends Number>)
        System.out.println(gm.doublingNum(5));

        CustomClass c1 = new CustomClass();
//        System.out.println(gm.doublingNum(c1)); // now not allowed
        // curently since doublingNum generic method accepring any type of data in it'argument, we can limit it by converting in bounded generic type
    }

    public static <E>  void printAnyType(E data){
        System.out.println(data);
    }
    public <V extends Number> double doublingNum(V Num ){
        return Num.doubleValue()*2;
        //Generics don’t support operators directly
        //Use extends Number when working with numeric generics
        // Java generics don’t work with primitives because Java generics work only with reference types, not primitives.
    }
}

class CustomClass{

}