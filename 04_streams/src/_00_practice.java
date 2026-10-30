import java.io.FileReader;

public class _00_practice {
    public static void main(String[] args)  {

        int age =15;
        try{
            checkAge(age);

        }
        catch (Exception e){
            System.out.println(e);
        }
        int num =-16;
        try {
            if(num <0) throw new NegativeNumberException("- h");
        }
        catch (Exception e){
            System.out.println(e);
        }
        System.out.println("AAAA");
        System.out.println(System.getProperty("user.dir"));
        try{
            FileReader fr = new FileReader("C:\\Users\\rjraj\\Desktop\\cc.txt");
            System.out.println(fr);
//            System.exit(0);

        }
        catch (Exception e){
            System.out.println(e);
        }
        finally {
            System.out.println("FINALLY");
        }
    }

    static void checkAge(int age) throws InvalidAgeException{
        if(age<20) throw new InvalidAgeException("htt noob");
    }
}

class InvalidAgeException extends Exception{
    public InvalidAgeException(String message){
        super(message);
    }
}

class NegativeNumberException extends RuntimeException{
    public NegativeNumberException(String message){
        super(message);
    }
}
