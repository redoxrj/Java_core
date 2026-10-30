public class _03_Constructor {
    public static void main(String[] args) {

//        Greeting g2 = new Greeting(); // wokring ,as within an project/package can access all classes conataing in that project/package
//        g2.greet();

        //below will throw error in compile time as Local variables(declared inside a method like main()) DO NOT get default values
//        int a; // int a=null (not allowed as primitives cannot store null)
//        int b; // can use Integer b = null; as wrapper/reference type can store
//        String str;    // can intiliazed it to null
//        System.out.println(a);
//        System.out.println(b);
//        System.out.println(str);

        //Java DOES give default values — but ONLY to instance/object variables and static variables, NOT local variables.
        //Local variables → MUST initialize manually
        //Instance(objet) / static variables → Java initializes automatically

        Complex c1 = new Complex();
        // constructur are invoked autimaticaly/implictely whenever a object is made(instantitiated) from a class
        //Initialization-->Giving a variable its initial value.
        //eg-int age = 25;
        //Instantiation-->Creating an object from a class, usually using new
        //eg-Student s = new Student();
        // if a class doesn't have a explicitly defined constructor,java automatcaily created default constirtyor at the runtime , this default consturor initilaze instance varibales with default values and finally retutns the created oobject with those values .
        // step1  : instantiation(iobject creation) ,step 2 :  initilization(seeting values)
        // consturyor are used for both instantiate and initilizae the object.
        // a consturyor can be overloaded but cannot be overrriden.
        // kisi bhi class se bannaey wala koi bhi object us class ke constructur se hokar gujarta hai
//        System.out.println(c1.a);
//        System.out.println(c1.b);
//        System.out.println(c1.str);
//        System.out.println(c1.bool);
//        c1.print();

//        Complex c2 = new Complex(4,99.9,false);
//        System.out.println(c2.a);
//        System.out.println(c2.b);
//        System.out.println(c2.bool);
//        c2.print();

        Complex c2 = new Complex(4,99.9);
        System.out.println(c2.a);
        System.out.println(c2.b);
        System.out.println(c2.bool);
        c2.print();


    }
}

class Complex{
    int a ;
    double b;
    boolean bool;
    String str;

    // constructors ko bhi method overload kr sktey h as below
    // just like default constrctor made by java no impact by just this
    public Complex(){ //constriuctur must be same name of class
        System.out.println("constriuctur called hua sabsey phely yeah");
        // har instance ke varible/property ko constroctor se hoke guzarna pdta h,isi constroctor se uski value set hoti hai either default/defined expliclty.
    }

    public Complex(int real ,double imaginery,boolean bit){
        a=real;
        b=imaginery;
        bool=bit;

    }
    public Complex(int real ,double imaginery){
        a=real;
        b=imaginery;
        bool=true;
    }

    void print(){
        System.out.println(a +"+"+b+"i" );
        System.out.println("bool" + " is " + bool);
    }

}


