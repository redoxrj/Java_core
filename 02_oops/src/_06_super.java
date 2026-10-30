public class _06_super {
    public static void main(String[] args) {

        Bike b1 = new Bike();
        System.out.println("Bike wheel is : " + b1.wheels);
        b1.start();

    }
}

class Vehicle{

    int wheels; String color;
    //A default constructor is the constructor Java automatically provides when you don't write any constructor.
    Vehicle() { // no-argument constructor
        System.out.println("Vehicle defualt constrictor invoked");
        this.wheels = 4;
        this.color="red";

    }
    Vehicle(int wheels) {
        System.out.println("Vehicle with wheels constrictor invoked");
        this.wheels = wheels;
        this.color="blue";

    }
    void start(){
        System.out.println("vehicle is starting");
    }
    void horn(){
        System.out.println("vehicle is horning");
    }

}

class Bike extends Vehicle{

    int wheels;

    Bike(){
        // super is used to invoke parent's class constuctor(default else matching signature) in child's class constructor
//        super(); // just super() must be first in constructor body
//        // sarre top level ke parents ka default constructor else matching signature constructor call hoga automaticlay then current/child class ka constructor call hogs
        super(3);
        System.out.println("Bike Constrictor Invoked");
        System.out.println(super.wheels); // parent class props access
        System.out.println(super.color);
        System.out.println(this.color);
        this.wheels=2; // wheels prop override by child class constuctor
        super.start(); // called again parent class method
    }


    void start(){
        System.out.println("Bike is starting");
        super.start(); // super keyword is used to invoke immediate parent's class methods and access props from child's class
        super.horn();
        Breaks br1 =  new Breaks();
        br1.applyBreaks(this);//bike version // so this can be used to pass current context/class's object(currnt object refernece) to another func that requires is, but super does NOT pass parent object reference,It only accesses parent members inside the same object
//        br1.applyBreaks(super); // wrong syntactically
        br1.applyBreaks((Vehicle)this);//vehicle version //upcasting,means Treat the current Bike object as a Vehicle reference(since Bike is a child class of Vehcile),Object does NOT change(still bike object in memory),Reference type(view) changes.
        //(Vehicle)this is upcasting the current Bike object to a Vehicle reference so that Java calls the Vehicle-version of an overloaded method at compile time, without changing the actual object.
    }

}
// NOTE : in case of inheritance , parent class's propserties with theier values and methods bundles up in a object form and passed azitize to child class, now upto child whether to use the same or modify something in it.
// this is also used to invoke currnt class consturctor by wrting this() in default current class constrcutor but at the first statement so super() cannnot be used and vice-versa(cannot use super() and this() both at once)

class Breaks {
    void applyBreaks(Bike bikeObj){ // a func that needs only Bike class's object(single){refrence} not any other class object
        System.out.println("Break is applying with Bike wheel " + bikeObj.wheels);

    }
    void applyBreaks(Vehicle vehicleObj){ // method overload
        System.out.println("Break is applying with Vehicle wheel " + vehicleObj.wheels);

    }
}