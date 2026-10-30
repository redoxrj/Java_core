public class _05_Inheritance {

    public static void main(String[] args){
        Dog d1 = new Dog();
        System.out.println(d1.legs);
        d1.walk();
        d1.walk("Tom ");
        d1.bark();
    }

}

class Animal{
    int legs=4;
    void walk(){
        System.out.println("animal is walking");
    }
    void walk(String name){
        System.out.println(name + " animal is walking");
    }
}

// 4 pillars of oops ->1.Inhetitance 2.Encapsulation 3.Polymorphims 4.Abstraction
// 1. this is Inheritance, child class inherits propeties and methods from it's parent though ,himself can have same props and methods
// n number of child classes can be made from  a single parent class
// inheritance can be heirarichal and multi-level(chainaing)
// no child class can share/inherits from  2 or more parent classes (multi-level inhetitance allowed but not mutiple)
// top level parent of any class is always an Object
class Dog extends Animal{
    String color="black";
//    int legs =5; // apne class mein mila toh thick else immdeidate parent class ki same prop ko utha liya
    void bark(){
        System.out.println("dog is barking");
    }

    // this is an exmpale of method overriding(coz overrided parent's class same method i.e,walk with same name and same args)
    // method overriding is an example of runtime-polymorphism while method overloading is an example of compile-time-polymorphism
    void walk(){
        System.out.println(this);
        System.out.println("Dog is walking " +this.legs + " "+ this.color);
    }
}
