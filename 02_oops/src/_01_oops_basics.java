public class _01_oops_basics {

    // main func is the starting point no matter what
    public static void main(String[] args){

        // class is bluprint(virtual/logical entitty)  while objects made by it are real entities(which we can intertact with)
        // class can only contain proopeties(variables) and methods(funcs)
        // classes definition stored in metaspace while objects are stored in heap meomry during runtime object creation(objects take memeory allocation ,while class doesn't)
        // int age =6;  --> declartion(left side) for primite data types
        // Human h1 = new Human();  --> declartion(left side) for non-primite data types(objects)// as h1 in this case show type of variable
        // h1(stack) stores a reference (address) to a Human object in heap memory.
        // Variable type = Human , Stored value = memory reference ,Actual object = created by new Human()
        //Primitive data types store actual values(size fixed), while non-primitive types store references to objects(size not fixed). string is also non-pri.(methods alloweed unlike primite)
        //Primitive data types do not have methods. All functions/methods in Java belong to classes or objects (non-primitive types).
        // h1 refrence varibale hai Human class type ka ,jo ki only Human Class ka bna hua object ka refercnce/adress hi store kar skta h , is case mein h1 stack memeory meih Human class ka ek bna hua object ka refrence/memory store kar rha h, new Human() se se default consturdt chlta hai object instanttiate the intitiate hotye hai or ek nya object ban jaata hai heap moenry mein(new) but store uska adress hi hota hai h1 mein.
        Human h1 = new Human();
        h1.name="rajnish";
        h1.age=24;
        h1.isMale=true;
        h1.walk();
        System.out.println(h1.age());

        Human h2 = new Human();
        h2.name="jaya";
        h2.age=122;
        h2.isMale=false;
        h2.run();

    }


}

// a java file can have unlimited classes in it but only class with the same name as file can be public // so only 1 main class can be public
class Human{
    String name;
    int age;
    boolean isMale;

    void walk(){
        System.out.println(name + " is walking");
    }
    void run(){
        System.out.println(name + " is running");
    }
    int age(){
        return age;
    }

}
