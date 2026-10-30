public class _06_Generics {
    public static void main(String[] args) {
        // Generics  means parameterized types(kind of customized data types).
        // it is possible to create classes/interfaces/methods(A Generic Entity)  that work with differnet data types with the help of Generics.

//        Dog d1 = new Dog(1,"Tommy");
//        Dog d1 = new Dog<>(1,"Tommy"); // now no warnings
        Dog<Integer,String> d1 = new Dog<>(1,"Tommy"); // Diamond operator (<>) // Angular
        System.out.println(d1.getDogName());

        // now suppose id can be any data type and name also as we dont know the exact data type it will be matched with , so there comes Generics(paramertrized data type)
        Dog<String,Boolean> d2 = new Dog<>("unique id",true);
        System.out.println(d2.getDogName());


    }
}

class Dog<E,VB>{ // Dog is a generic class here with two type parameters : E → type of id ,V → type of name
//    int id;
//    String name;
    // these are Generic fields(fields now adapt to whatever data types are passed at object creation time)
    // “We don’t know the exact data type beforehand — so we parameterize it.”
    E id;
    VB name;

    Dog(E id,VB name){
        this.id=id;
        this.name=name;

    }

    VB getDogName(){
        return name;
    }
}
