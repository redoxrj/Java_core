package _10_Abstraction;

public class MainClass {
    // classes and methods can be abstracted using abstract keyword

    public static void main(String[] args) {
//        Vehicle v1  = new Vehicle(); // now not allowed,abstract class cannot be instantiated(objects nhi ban skety) only child/sub classes ban skety

        // now to use abstract classes(to access members[props and methods] from  it) since we made child class from it
        Car c1 = new Car();
        c1.accelerate();
        c1.applyBreak();
        c1.honk();

    }


}

// asbtraction classes and methods are just a concept like ek vehicle bnao jismien accelertae and applyBreak methods ho , wo methods kasie hongey wo uske child/sub classes define krneegy
abstract  class Vehicle{
    abstract void accelerate(); // abstract methods ki body nhi honi cchayie ,only declaration not definition(non-implemented methods)
    abstract void applyBreak();

    void honk(){ // abstract class can contain both abstract methods and regular methods
        System.out.println("vehilce is honking");
    }
    // abstract method must be within an abstract class allowed
}

class Car extends Vehicle{ // wo child class jo abstract class ko extend kar rhi hai either usko bhi abstract class bannana pdega ya us parent abstract class ke saare methods ko implemnt(define krna hi pdega mandatory) + apney chhahey toh kar skta hai extra

    @Override // just an annotation ki khin method ka naame check krney ke liye mistake toh ni hogyi naam mein
    void accelerate() {
        System.out.println("car accelerating now");
    }

//    @Override //now @Override not valid coz parnt ke pas y methd nhi h
    void acceleratx() {
        System.out.println("car accelerating x now");
    }

    @Override
    void applyBreak() {
        System.out.println("car break apply now");

    }
    // upto child class whether to Override honk method or not
}

// Java Abstraction is an imp. oops pillar that allows to hide unnecessary detials and show only nedded info. // managing omitting/hiding data (high-lever view) through 1. abstract classes 2. interfaces
// eg- vehicle ki ye ssari required proerties set kr do ban gai aapki customized vehicle no need behind the scenes kaise bna ek vehicle