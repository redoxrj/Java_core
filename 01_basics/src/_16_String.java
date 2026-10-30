
public class _16_String {
    public static void main(String[] args) {
        // String is an  object in java represenets sequence of charcaters
        // non-primitive data types (made from  primitive char primitve datyepe)
        // arrya of charters works same as Sring

        // two ways to create a string :
        // 1 . string literal  // more optimized coz of string pool // more memoery allocation opmitimzation // if exists the same value(text but case-sensitive) of string in string pool in heap momory will point to this same value instead of creating new value in string pool in heap moemry

        String name ="raju";
        System.out.println(name);

        //2 . by string in-bulit class
        String name2 = new String("raju");
        System.out.println(name2);

        // string is immutable -> state/data cannot never be changed
        // even by doing this
        name =name  + " kumar";
        System.out.println(name); // that original value will never chnaged/replaced/concated in the heap momery/string pool , later this unused value which is not refernceing to any variable will be dellocated by garbage collector but will not chnage once defined
        // new value(raju kumar) will be pointed out by this new variable but older orgninal value(raju) will not be chnaged ever.
        // varibles(refernces) eg-name here that is pointing to a value ,eg -raju in heap memory is stored in stack memory

        String place ="delhi";
        String place2 ="delhi"; // pointing to same delhi value/memory adress in string pool in heap momery
        String place3 =  new String("delhi"); // pominting to difrent memory adress in heap momomery
        String place4 =  new String("DELHI");

        // in primitve data types == opretaor compares valyue but in non-primitve data types(since String is an object) compares refernces(varibales names)  if they are poinitng to same memory adresss
        System.out.println(place==place2); // true
        System.out.println(place==place3); // false
        System.out.println(place2==place3); // false

        // to compare content/value inside two string
        System.out.println(place.equals(place3)); // true
        System.out.println(place.equals(place4)); // false ,since java is case-sentitive
        System.out.println(place.equalsIgnoreCase(place4)); // true

    }
}
