package _08_Encapsulation;

public class Person {
    //Encapsulation is the process of grouping together related data(methods and properties)of any entity in a single class.(just like capsule)
    private int age;//no direct access avialavle coz of private

    // now making setters and getter methods for data hiding/secure property access if required
    public void setAge(int age){
        Boolean isChangeAllowed = true; // (based on a condition)
        if(isChangeAllowed) this.age=age; // this is used to access current class property inside it's any method defined in that class
        // thts' how we can achieve data hiding and data control with the help of encapsulation
        //again this keyword used to refer/access/set to the current object's instance variable
        // no need of this when there is no naming conflict.
        //this keyword always refers to the object on which the instance method is currently executing.


    }
    public int getAge(){
        Boolean isGetAllowed = true;

        return isGetAllowed? this.age : -1;
    }



}
