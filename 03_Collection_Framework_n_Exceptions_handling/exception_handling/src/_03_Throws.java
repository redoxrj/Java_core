public class _03_Throws {
    public static void main(String[] args) {

        try{

        System.out.println(divideByZero(5));
        }
        catch (Exception e){
            System.out.println("exception handled");
            System.out.println(e);
            System.out.println(e.getMessage());
        }

    }
    // throws keyword is just a precationary method,that is used to denote a particaular method might give a particular Exception(or just generic Exception)  in future,so devs can prepare/handle accoringly while using the method/func
   static int divideByZero(int a ) throws ArithmeticException{
        return a/0;
   }

    // note : any varibale or method must be written inside a class
}
