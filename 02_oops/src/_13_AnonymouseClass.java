public class _13_AnonymouseClass {

    public static void main(String[] args) {
        // AnonymousClass is a nested/inner class that doesnot have any name
        // Types :
        //1. a superclass that an anonymous class extends
        //2. an interface that an anonymous class implements

//        class SubClass extends OuterClass {
//
//        }
        // so , we do like this to an anonymous class
        OuterClass outerClassObj = new OuterClass(){ // now works like it conatins physical class but actual an anonmous class(sub class ka naame likhney ki jrroat ni), and ye jo anonmous class h wo OuterClass ki child class hai // sirf ek baar use ho skit hai hai anonumoisr class and it's object
            // actually this outerClassObj is a subclass/child class oject not OuterClass(parent) ka object

            @Override
            void outerMethod() {
                // overrrite method if u wnat
            }
            void hello(){

            }
            // jab humein pta hai koi chiz 1 hi baar use krni hai but uske liye uska subclass/child class banana pdega better use anonymous class so that no involvemnt of physical subclass/child class ,eg- jab ek class ko use krke dusri class ko extend krney ke liye(but only 1 time) tab best rhega use krna anonymous class
        };

        //2. Interface ke case mein anonymous class
//        SuperInterface superInterfaceObj = new SuperInterface(); // not allowed jo ki true hai interface ka instance nhi ban skta ,so
        SuperInterface superInterfaceObj = new SuperInterface(){ // again we made anonymous class here using interface but actually ye interface ka object ni hai but object hai virtual created anonymous class ka
            public void hello(){
                System.out.println("hello");
            }
        };
// NOTE : anonymous class ke multiple objects nhi ban sktey sirf ek hi object ban skta
    }
}

class OuterClass{

    void outerMethod(){

    }

}

interface SuperInterface{
    void hello();
}