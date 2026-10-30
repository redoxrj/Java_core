public class _02_Variables {

    public static void main(String[] args){
        // 8 primitive data types in java + non-primitve also(String,Arrays etc)
        int marks=45;
        boolean isMale=true;
        long views= 45456565656L;
        byte smallNum =44;
        float num1=456.5f; // now this will treat as float else double by default
        double num2 =45.6666666666; // more precise of fractions
        char myCharcter='C'; // single only possible with single quote in douvle quote it becomes string
        /*System.out.println(marks);
        System.out.println(isMale);
        System.out.println(views);
        System.out.println(smallNum);
        System.out.println(num1);
        System.out.println(num2);*/

        byte num3=45;
        int num3Int = num3; // small datatype to big datatype converions  is easy and implicterly conversion // big baalti and small baalti inside each other logic

        System.out.println(num3Int);

        // big datatype to small datatype converions  is not easy and is explicrtetly conversion // lossy compressions/converision // casting data type
int largeNum=4545;

byte largeNumByte = (byte)largeNum;
        System.out.println("largeNumByte :" + largeNumByte); // in proper unexpected result

        int numx = 128;
        byte numxByte = (byte) numx;
        System.out.println(numxByte);



    }
}
