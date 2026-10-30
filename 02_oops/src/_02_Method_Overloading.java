public class _02_Method_Overloading {
    public static void main(String[] args) {

        Greeting g1 = new Greeting();
        g1.greet();
        g1.greet("rajnish");
        g1.greet(5);
        g1.greet("rajnish",5);
        //this is called method overloading , when we have same name of functions in same class with differs in numbers/data types of arguments
        //compile time (polymorphism)

    }
}

class Greeting{

    void greet(){
        System.out.println("Hellow!");
    }
    void greet(String name){
        System.out.println("Hellow! " + name);
    }
    void greet(int age){
        System.out.println(age + " Hellow! "  );
    }
    void greet(String name,int age){
        for(int i=0;i<age;i++){
        System.out.println(age + "Hellow! " + name  );

        }
    }


}
