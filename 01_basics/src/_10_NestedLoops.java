public class _10_NestedLoops {
    public static void main(String[] args) {

//        for (int i = 1; i <=5; i++) {  // print 1 to 5
//            System.out.println(i);
//
//        }

  // print 1 to 5 -> but 10 times so nested loop
        for (int count = 1; count <=10 ; count++) { // external for count how many
            for (int i = 1; i <=5; i++) { // internal for excuete kaam
                System.out.print(i);
            }
            System.out.print("|");

        }
    }
}
