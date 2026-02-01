public class _15_Math {
    public static void main(String[] args) {
//        double age =45.9;
//        System.out.println((int) age); // 45

        System.out.println(Math.min(4,5));
        System.out.println(Math.floor(56.9));
//        System.out.println(Math.round(4.7));
//        System.out.println(Math.round(4.5)); // 5
//        System.out.println(Math.pow(2,10));
        System.out.println(Math.random());  // ->[0,1)
        System.out.println(generateRandomBetweenRange(10,20));

    }

    static int generateRandomBetweenRange (int a ,int b){  // [a,b]
//        return (int) (Math.random() * 6)+1; // better ,already casted to int //(int)6.99->6
//        return (int) Math.floor ((Math.random() * 6)+1); // work same but extra func call

        return  (int) (Math.random() * (b-a+1))+a;
    }
}