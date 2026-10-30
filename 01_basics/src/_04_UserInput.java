import  java.util.Scanner;  // packcage.package.Class

public class _04_UserInput {
    public  static  void main(String []args){

        Scanner sc =  new Scanner(System.in); // Scanner Class ka object bnaya
        System.out.println("Enter Number 1 ");
        double num1 =  sc.nextDouble();
        System.out.println("Enter Number 2 ");
        double num2 =  sc.nextDouble(); // sc.next() for string
        double result = num1+num2;


        System.out.println("your adddition result is : "+result);
        sc.close(); // recomndded to close scanner object unused vriabels so no mermory leakeage , that waht java jvm's garabbage collector not able to do this here properly like in other casess
    }

}