import java.util.Scanner;

public class _17_String_2 {
    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("enter firstName");
//        String firstName = sc.nextLine(); // stores full entered string line as a whole // recomenndaded when taking full string as input
//        Scanner sc2 = new Scanner(System.in);
//        System.out.println("enter lastName");
//
//        String lastName = sc2.next(); // only takes first word just before 1st space ignores rest
//
//        System.out.println("your full name is " +firstName+" "+lastName);

        String name ="   mY Name is R  ajnish    ";
//        System.out.println(name.trim().toLowerCase());
//        System.out.println(name.trim().toUpperCase());
//        System.out.println(name.charAt(2));
//        System.out.println(name.replace("Name","YOYo"));
//        System.out.println(name.substring(1));
//        String[] arr =name.split(" ");
        String[] arr =name.trim().split(" ");
//        System.out.println(arr);
//        for (String item : arr) {
//            System.out.println(item);
//
//        }
        char[] arr2 = name.toCharArray(); // converting a String into char[]
        System.out.println(arr2);
                for (char item : arr2) {
            System.out.println(item);

        }

    }
}
