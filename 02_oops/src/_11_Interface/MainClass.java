package _11_Interface;

public class MainClass {
    public static void main(String[] args) {
        // interface is full abstract class though after java 8, interfaces allowed default methods apart from  pure abstract methods
        // like abstract classes interface's object cannot be created ,same method used to access it members as in abstract classes.

        Dog d1 = new Dog();
        d1.walk();
        d1.shout();
        d1.eat();
        System.out.println(d1.eyes);
//        d1.eyes=3; // not allowed final variable
        d1.bath(); // nothing will happene if nothing defined anywhere


    }
}

interface Human{
//    public abstract void walk();
    void walk(); //methods in a interface are implicitly public(to satisfy point why it is made) and abstract
//    public static final int eyes =2;
     int eyes =2; // properties in a interface are implicitly public and static and final also
    void eat();

//    void bath(); // suppose kahbi bhi ek nya abstract method add kiya ksii exisiting interface mein toh un saare classes ke pass jaake jisney ye interface implement kr rkhai hai usmien ja jake is method ko defin krna pdega(major problem) --> solution : made the newly added method in interface as default
    default void bath(){ // must have body even empty body allowed
        System.out.println("default Human bath");
    }

}

interface Animal{
    void shout();
    void eat();
    

}

class Dog implements Animal,Human{ //implements in case of interface
    // so single class can implements multiples interfaces,that's the power of interfaces(multi-level inheritance allowed) unlike in heritance/abstract classes mutil-level inheritance is not allowed

    @Override
    public void shout() {
        System.out.println("Dog is shouting");
    }

    @Override
    public void eat() { // both eat method in both interfaces are just abstreact methods is just decleared not defined hence there was no ambiguity and easy to ovverite/make eat method define ,hence multi-level inhetitance achieved in case of interfaces(widely used thing in industry)
        System.out.println("Dog is eating");

    }

    @Override
    public void walk() {
        System.out.println("Dog is walking");

    }
}