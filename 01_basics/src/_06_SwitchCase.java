import java.util.Scanner;

public class _06_SwitchCase {

    public static void main(String[] args) {
//        int day = 1;

        Scanner sc = new Scanner(System.in);
        System.out.println("enter a day number");
        int day = sc.nextInt();
        switch (day) {
            case 1:
                System.out.println("today is monday");
                System.out.println("yeah");
                break;
            case 2:
            case 3:
                System.out.println("today is tuesady");
                break;

            case 4:
                System.out.println("today is thurdsay");
                break;

            case 7:
                System.out.println("today is sunday");
                break;

            default:
                System.out.println("invalid input!");
        }
    }
}
