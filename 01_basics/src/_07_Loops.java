import java.util.Scanner;

public class _07_Loops {

   public  static void main(String[]args){
//       for (int i=0;i<=100;i++){
//           System.out.println("hello Rajnish");
//       }

       Scanner sc =  new Scanner(System.in);
       System.out.println("Eneter a number for it's table/upto sum first n natural numbers ");
       int num =  sc.nextInt();

//       for (int i=1;i<=10;i++){
//           System.out.println(num+" X " +i +" = "+num*i);
//       }
       int sum =0;   // 1+2+3+4+5 =15
       for(int i=1,j=343;i<=num;i++,j--){ // can add mutiple things but all variables declared in the first part must be of the same type.
           sum+=i;
       }
       System.out.println("total sum of first n natural :"+sum );

   }
}
