public class _02_Finally {
    public static void main(String[] args) {

        try{
            int result = 5/0;
            System.exit(0); //successful or normal termination
        }
        catch (Exception e){
            System.out.println(e);
            System.out.println(e.getMessage());
            System.exit(1); // unsuccessful or abnormal termination(or any non-zero value)
        }
        finally { // finally block will run without catch block also,finally is the place where we fnially close db connection/pool or close the opened file on which we are performing operation
            System.out.println("finally running");
        }

        // finally block will not run in foloowing cases :
        //1.System.exit(int status) coz  because the program's execution stops at the point where System.exit() is called.
        //2.an exception occurs in the finally block
        // 3. the death of a thread

    }
}
