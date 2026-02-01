package _09_StaticKeyword;

public class MainClass {
//class members(props. and methods) can be static or non-static

    static void hello(){
        System.out.println("hello static");
    }
    void hi(){ // non-static
        System.out.println("hi non-static");
        hello();//static methods allowed in non-static method
    }
  static { // static block are used to intiliaze values/do some work before main method (during class loading in memory time) ,all static blocks will do theier work first then main methods comes.
      System.out.println("printed worked before main method : static 1");
  }

    public static void main(String[] args) {
        System.out.println("main method started");
        MainClass.hello(); // no need to create MainClass object
        hello(); // this also works well by writing directly
        //MainClass.hi(); // not allowed as non-static methods are not allowed directly//to run in a static method but static methods are always //welcomed/allowed to run in static method
        //also static methods are allowed to run in non-staatic methods, //that's why it is recommended to make methods as static most of //times as we do use main method as static (entry point of our code).
        MainClass m1 = new MainClass();
        m1.hi(); // now allowed as we made obj of MainClass to run it's non-static method hi()

        System.out.println(Person.Pi); // better//as no need to create instance
        Person p1 = new Person();

        System.out.println(p1.Pi);
        p1.Pi=23.3;
        Person p2 = new Person();
        System.out.println(p2.Pi); // since single copy shared among all
        System.out.println(p1.Pi);
        System.out.println(Person.Pi); // better

        System.out.println(Math.max(4,5)); // Math is public class so accessed anywhere while max method is static so no need to create Math instance to use it we can use directly that too in a static main method.
        // we should make those methods static which does not requires to create object of that class to run that method(faaltu mein q bnaaye object wo simple* sa metyhod run krney ke liye)

        System.out.println(Person.countHowManyObjectsMade);



    }

    static {
        System.out.println("printed worked before main method : static 2");
    }
}
