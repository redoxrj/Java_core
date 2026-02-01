package CustomPackage.io;

public class Parent2 {
    public String name;
    private String smartphone="Xioami";
    int age ; // default
    protected String DOB;

}

class Child2  extends Parent2 {
    Parent2 p1 = new Parent2();
//    p1.name="rakk";//wrong as statements NOT allowed directly inside a class
    //They must be inside: a constructor or  a method
    Child2(){
        p1.name="shyaam";
//        p1.smartphone="nokia"; //  not allowed as it has private access in some other class
    }

}