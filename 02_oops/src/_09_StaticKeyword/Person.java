package _09_StaticKeyword;

public class Person {
    // if want to access class members(props. and methods) without creating instance/object of the class we need to make the class members(props. and methods) as static
    // static props. and methods can be called directly by writing the name of the class without the need to make obj out of it.
    // static varaibles and methods are properties and methods of that class respc instead not depends on future objects made up of that class(static methods and props .belongs to class rather than  instnace of the class).
    // static members does not depend on the object that will make in future rather jab class banti hai tabhi wo load ho jaati h
    // object creation of a class during runtime so runtime memory allocation happens while for static props. and methods of a class  memoery allocation takes place in  compile time/when the class is loaded in memoery(single copy shared amoang all class instances,change reflects accross all objects in case it changes by an obj).
    //static methods and props. defined in a class are class methods and props.
public static double Pi =3.14;
    private int age;
    public static int countHowManyObjectsMade =0;
    public static final String schoolName ="govt boys"; // class ki property hai isliye static h, kabhi chanz ni ho skti isliye final h
 // Math.PI mein PI final value h
    public Person(){
        countHowManyObjectsMade++; // since it was static variable no need to write this. to access it ,coz static ke ander toh koi obj ban hi ni rha (same with cannot use super as well)
        // it is not recommeded to change static variable by any created object as it will effect the value in all objects.
    }





}
