public class _12_InnerClasses { // actually this is a outer class

    // inner/nested classes means class inside a class(outer) , it can be 2 types
    // 1. non-static inner class
    // 2. static inner class

    class nonStaticInnerClass{ // non-static inner class
        int age=12;
    }

    static class StaticInnerClass{ // static inner class
        int age=22;
    }

    public static void main(String[] args) {
        // now to use non-static class members, we have to make object of Outer class first coz non-static things not allowed in static method
//        _12_InnerClasses outClassObj =  new _12_InnerClasses();
//        nonStaticInnerClass innerNonStaticClassObj = outClassObj.new nonStaticInnerClass();
        // or
        nonStaticInnerClass innerNonStaticClassObj = new _12_InnerClasses().new nonStaticInnerClass();
        System.out.println(innerNonStaticClassObj.age);

        // while to use static inner class members, outer class instance creation is not required at all
        StaticInnerClass staticInnerClassObj = new _12_InnerClasses. StaticInnerClass();
        System.out.println(staticInnerClassObj.age);

        // inner classes is used for code-reusablity , eg- motherboard class(outer class) that contains inner classes like register,capacitor etc. ,you just make object of that outher MotherBoard class and be tension free.(apney aap ban jauyeegi uske ander inner clases saari)
        // inner classes allso provides encapsulation(group related data) and some level of absraction.(hided inner classes [data]).



    }
}
