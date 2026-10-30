import java.util.ArrayList;

public class _05_Wrapper_Class {
    public static void main(String[] args) {
        // a Wrapper class is a class whose object wraps or contains primitive data types. eg- int(primitive data type ) ka wrapper class Integer hota h
        // just like
//         class Integer{
//            int data;
//         }
// 1. the classes in java.util.package handles only object and hence wrapper classes needed(does'nt support primitve data types directly)
 //2. data strctures in collection framework (eg-ArrayList,Vector etc.)store only objects(refrence type) and not primitve data types hence wrapper classes needed.(collection framework  does'nt support primitve data types directly)
  //3. an object is required to support synchronization in multithreading system.


   //Autoboxing :-> automatice converison of primitive data types into object of thier coresspding wrapper classes.
        //eg-> converisoion of int to Integer etc.
//  Integer obj =  new Integer(5); // deprecated way
//        System.out.println(obj);
  Integer obj2 = Integer.valueOf("5"); // best way // alwys gureantted(value) in Integer form
        System.out.println(obj2 +2);
        Integer obj3 = 45; // autoboxing
        System.out.println(obj3);
//        ArrayList<int> a = new ArrayList<>(); // not allowed(direct primitive data type in collection framework)
        ArrayList<Integer> a = new ArrayList<>(); // allowed(Integar that is present in wrapper class object) // collection framework only supoports not primitive-data types
        Boolean bool =  Boolean.valueOf("false");
        System.out.println(bool);

        //Unboxing :-> reverse of  Autoboxing ,i.e,automatice converison of an object of wrapper class into its coresspding primitive data type.
        //eg-> converisoion of Integer to int  etc.
     int age = obj3; // unboxing
        System.out.println(age);

    }
}
