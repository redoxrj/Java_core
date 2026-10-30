class _01_Main {
    public static void main(String[] args) {
        // exception--> unsual error that comes abnormaylly during runtime/compile ,that terminates the program at that point of exception.
        // 2 types : 1. Runtime exception  2. IOExceptions

        // 1.Runtime exception/unchecked exption --> comes during runtime due to programming error(generally by developers' code)
        // eg-Null pointer acesss(Null pointer Exception),ArrayIndexOutOfBoundsException,Arithmetic Exception(dividing a number by 0) {these exception classes are child clases of Exception class in Java}

        //2. IOExceptions/checked exption -->exceptrions that comes during compile time(cheked by compiler of java present in jdk)
        // eg- tryting to open a file that does'nt exists(FileNotFoundException)

        System.out.println("hello");

        int []arr = new int[5];

//       try{
//
//           int result = 5/0;
//           System.out.println(arr[8]);
//       }
//       catch (ArrayIndexOutOfBoundsException e){ // ArrayIndexOutOfBoundsException is a class ,It extends RuntimeException -→ Exception -→ Throwable // “Only catch this specific exception.”
//         // e is a reference variable /exception object(JVM creates when the error happens)
//           // ArrayIndexOutOfBoundsException e = new ArrayIndexOutOfBoundsException(...); // but the JVM does this automatically.
//           System.out.println("Exception handled | ArrayIndexOutOfBoundsException");
//           System.out.println(e); // e.toString()  / same thing automatically invoked
//           System.out.println(e.getStackTrace()); // return array //weird output
//           System.out.println(e.getMessage());
//       }
//       catch (ArithmeticException e){
//           System.out.println("Exception handled | ArithmeticException");
//       }

//       // METHOD 2 :
//        try{
//
//            int result = 5/0;
//            System.out.println(arr[8]);
//        }
//        catch (ArrayIndexOutOfBoundsException | ArithmeticException e){ //
//            System.out.println("Exception handled | a Specific runtime expceion");
//
//        }
//        catch (RuntimeException e){
//            System.out.println("Exception handled | RuntimeException");
//        }

        // METHID  :3

        try{

            System.out.println(arr[8]);
            int result = 5/0;
        }
        catch (Exception e){
            System.out.println("Exception handled | generic");
            System.out.println(e.getMessage());
            System.out.println(e.getClass());
        }

        System.out.println("hiiiiiii");

    }
}