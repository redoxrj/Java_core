import java.util.Scanner;

public class _04_Throw {
//    public static void main(String[] args) throws Exception {
//    public static void main(String[] args) throws CustomError {
    public static void main(String[] args){
        // throw keyword is used to throw an custom/desired/explicterly error/exception.

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your age");
        int age = sc.nextInt();

//        if(age>100){
////            throw new Exception("Age cannot be greater than 100 Exception");
//            throw new CustomError("Age cannot be greater than 100 Exception");
//        }
        try{
            if(age>100){
//            throw new Exception("Age cannot be greater than 100 Exception");
                throw new CustomError("Age cannot be greater than 100 Exception");
            }
        }
        catch (Exception e){
            System.out.println(e);
            System.out.println(e.getMessage());
        }
        System.out.println("helllloww");
    }
}

// CustomException
class CustomError extends  Exception {
    CustomError(String message){
        super(message); // calling parent class(Exception) constructor using super to set CustomError Message in CustomError constructor
    }
}
