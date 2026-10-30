public class _14_Functions {
    public static void main(String[] args) {

//        String names[]={"raju","shyaam"};
//        System.out.println(names[0]);
//        String[] names2 ={"raju","shyaam"}; // also a valid method to declare and intilizae an array-> same way as an paramter in main method
//        System.out.println(names2[0]);

        // we can run main method with pre-defined customized input paramters/arguments and that will be String array
//        System.out.println(args[0]);
//        System.out.println(args[1]);
        for(String element : args){
            System.out.println(element);
        }

        System.out.println(1);
        greet(); // static method can only be called from a static method/context
        // static method means those wo dont require/deal with object creation from any class to run a func ,i.e bina object banaye kiski func ko run kr paaye that's why static keyword is used
        // function call stack will follow same as js
        // java is strict so exact parmater dattype and respec. place and no of parmaters nededed exactly
        double result = average(5,10,true);
        System.out.println(result);
        double result2 = average(5,10,false);
        System.out.println(result2);
    }

    static  void greet(){ // void coz this func will return nothing
        System.out.println("hellooo!");
    }


    // public -> access modifier ->here puvlic means this method can be also accessed  by any other  outside class
    // static -> no need/invovlment to create an object to run this func
    // double _> return data type
    // avergae -> func name (any) ->folows variables naming convention
    public static double average(double a , double b, Boolean shouldAverage){
        if(!shouldAverage){
            return -1;
        }
        double result = (a+b)/2;
        return result;

    }
}
