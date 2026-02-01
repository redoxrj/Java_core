public class _05_IfElse {
    public static void main(String[] args) {
        int rating =5;

        if(rating <3){ // if else if ..... else ladder /nested
            System.out.println("Your rating "+rating+" is poor");
        }
        else if(rating <=4){
            System.out.println("Your rating "+rating+" is avg");
        }
        else{
            System.out.println("Your rating "+rating+" is super");

        }

        Boolean isReading=false;
//        isReading? System.out.println("jerr") :  System.out.println("jerr"); // not valid as in java terneray oopetraor excpets botth sides to retrun a value not void(which in anbove case sout/println() returns viod actuallu tat's why)
        //Use ternary to choose a value, not to execute code

        String result = isReading ?"yes reading" :"not reaidng";
        System.out.println(result);

    }
}
