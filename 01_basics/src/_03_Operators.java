public class _03_Operators{

    public  static void main(String[]args){
//        System.out.println("Hello");
//        main2(args);  // jvm looks for only one main method only entry point

        int a =12;
        int b=7;

//        double c = a/b; //1.arithmetiv oprtaors
        double c = a/(double)b;  // make atleast one double/float (real)
        System.out.println(c);

        b+=5;  //2.assigment operators
        System.out.println(b);

        System.out.println(a==b); //3. relational opertaors->always boolean result
        System.out.println(5=='5');
        int x =5;
        String s ="5";
        System.out.println(s);
//        System.out.println(x==s);

        Boolean ff =true;
        Boolean fs =false;

        System.out.println(ff && fs);//4. logical opertaor

        //5 . bitwise opertaors --> soon

        //incremert/decrement oprators:
        x++; // x=x+1 //x+=1
        System.out.println(x);
        System.out.println(x++);
        System.out.println(x);
        System.out.println(++x);
        main3(args);



    }

    public static void main2(String[] args) {
        System.out.println(22);

    }

    public static void main3(String[] argsx){
        System.out.println("main3");
    }

}