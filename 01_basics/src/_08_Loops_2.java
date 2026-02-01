import java.util.Scanner;

public class _08_Loops_2 {

    public static void main(String[] args) {
//        int num=10;   // 1 to 10 table
//        for(int i=1;i<=num;i++){
//            for(int j=1;j<=10;j++){
//                System.out.println(i+" X "+j+" = "+i*j);
//            }
//        }

//        int num=1;
//
//        while(num<=10){ // we use while loops when we dont how many times the loop will run pehly si hi / intiliaztion as we seen in  classic for loop only we know is the condition // don't know the numbrt of iterations in starting but only know the loop exit conditon
//            //eg- while(not understtood concept){ learn()}, we dont know times
//            System.out.println("hello ,"+num);
//            num++;
//        }

        //better

//        Scanner sc = new Scanner(System.in);
//        String userInput="n";
//        while (!userInput.equalsIgnoreCase("y")){ // == for string used to compare object references (memory locations) while .equals used to compare text inside it
//            System.out.println("do you undretand this concept ? y/n");
//             userInput = sc.next(); // to capture string
//        }
//        sc.close();

        // do while loop -> execuetes atleast once no mattter what the contion is eg-dinoauur game chrome
        int num =9;
        do{
            System.out.println(num);
        }while (num<5);
    }
}
