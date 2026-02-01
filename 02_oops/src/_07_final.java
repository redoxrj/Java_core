public class _07_final {

    // final keyword is a non-access modifier that is used to define entties that cannnot be changes or modified.
    // 3 types ->
    // 1 .final varaible--> that variable is final now cannot be changed later
    // 2.final method -> that nethod is final now cannot be changed/ovverride even by its subclasses(child classes) once declared
    // 3 . final class -->  that class is final cannot make/derive child class from it once declared

    public static void main(String[] args) {
        final int epfRatio = 5;
//        epfRatio=10; // not allowed //1.type : final type
        System.out.println(epfRatio);

        Parent p1 = new Parent();
//        p1.wheels =22; // not allowed //1.type : final type
        System.out.println(p1.wheels);

    }
}

class Parent {
    final int wheels=6;
    Parent(){
//        this.wheels =10; // not allowed //1.type : final type
    }

    final void  run(){
        System.out.println("Parent is running");
    }
}

class Child extends Parent{
//    void run(){ // not allowed //2.type : final method
//        System.out.println("Child is running");
//
//    }
}

final class Yoyo{
    int age =6;
}

//class childYoto extends  Yoyo{ // not allowed //3.type : final class
//
//}