import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class _17_Set_HashSet_Custom {
    public static void main(String[] args) {
        // while using Set and HashSet for primitive data types we dont need to implement hashcode and comparison logic but both are required when using custom class's custom objects with HashSet so the objects can be differentiated/ Hashset to work.

        // alwyays prefer to write interface name on left side and the class who is implementing that interface on the right side(mostly) as we already get all methods of the interface
        Set<Student> set = new HashSet<>();
        Student s1 = new Student(1,"Raju");
        Student s2 = new Student(1,"Raju");
        System.out.println(s1); //or s1.toString()//default created object printing/toString() as : className+@+hashCode(hashString)
        System.out.println(s1==s2); // always false, Even if their data matches, they live at different memory locations Even if we override .equals() method
        System.out.println(s1.equals(s2)); // should be true if just rollNo is the factor(by our desire) and also true if all key:value present are equal is the factor(by our desire)
        // defualt object1.equals(object2) returns true if and only if object1 and object2 refer to the same object (object1 == object2 has the value true) {“Are these two references pointing to the SAME object?”} , therefore we have customize this logic and Override .equals() method
        // by default with no customized ovverride method of .equals() ,s1.equals(s2) will return always false coz Object.equals() compares memory addresses, not data.
//        System.out.println(s1.equals(s1)); // true by default // coz same object -> same memory location/adreess hence s1==s1
        // now s1.equals(s2) giving true since we customized/override the actual default logic(that was return s1==s2)

        set.add(s1); // adding custom object of custom class in set/HashSet
        set.add(s2);
        set.add(new Student(1,"Shyaam"));

        System.out.println(set); //set.toString()
        System.out.println(set.size()); // should be 1 if rollNo is p.key
        System.out.println(Color.Red);

    }
}

class Student{
    int rollNo;
    String name;

    Student(int rollNo, String name){
        this.rollNo = rollNo;
        this.name=name;

    }

    // Ovverding default toString() method of Object(Object class) as every class in java is implicitly extends Object(Object class) as it was printing weird string for every Object made.(getClass().getName() + "@" + Integer.toHexString(hashCode());)
//    public String toString(){
//        return  "Student { rollNo : " + rollNo + "," +" name : "+name  +  "}";
//    }

    // below is IDE generated toString() method
    @Override
    public String toString() {
        return "Student{" +
                "rollNo=" + rollNo +
                ", name='" + name + '\'' +
                '}';
    }

    // below also are IDE generated methods
    @Override
    public boolean equals(Object o) { //o object lega of type Object in args
        if (o == null || getClass() != o.getClass()) return false;
        //getClass() != o.getClass() ensures Even if fields match, different classes objects are not equal(strict type checking).
        Student student = (Student) o; //We safely cast after type check.(object o ko cast kiya iss trah ka class(Student) ka object bananey mein) ,Now we can access: student.rollNo,student.name
        return rollNo == student.rollNo ; // if only rollNo is the factor
//        return rollNo == student.rollNo && Objects.equals(name, student.name); // if both rollNo and name  is the factor
        // NOTE : int(rollNo) is primitive that's why compared with ==
        // String(name) is non-primitive/object that's why compared with Objects.equals() method
    }

//    If you override equals(), you MUST override hashCode() {Golden Rule}
    // coz Java contract says :
    // If a.equals(b) == true
    // then a.hashCode() == b.hashCode() MUST also be true
    // now All objects with same rollNo will have → same hashCode->Same bucket {easily notice by HashSet/Set so no duplicates allowed} assuming .equals() method also returning true
    //HashSet → hashCode first comparison, .equals() second comparison
    @Override
    public int hashCode() {
        return Objects.hash(rollNo); //just rollNo as P.key/uniqueness
//        return Objects.hash(rollNo, name); // in case of both as P.key
    }
}

enum Color{ // enum is used when we have to choice in limited things only(choose from only options present/defined)
    Red ,Green ,Blue;
}