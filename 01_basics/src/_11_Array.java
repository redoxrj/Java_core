public class _11_Array {
    public static void main(String[] args) {
        // array is aleways stiored in consesctive meemory location(it's eleemts) // so easily find any index value if known the first 0th index adress
        // nth index adres =address of 0th index + (size(of data type) + nth index)
        // array is always made of any data type(primitive) but all elements must have same data atype
//        int age[]; // arrary declartion
//        age = new int[5]; // memroy allocation ki 5 size(length) yaani yaan 0-4 indexing and each memeory size 4 bytes(since int) so total 20 bytes.pre fixed consectivu memory location adress assign kar di jaayegi sabko

        // one-liner

        int age[] = new int[5];
        System.out.println(age[1]); //by default int array ke case mein sabhi indexes/blocks mein 0 store ho jaata pre(default initial value)
        age[2]=110;

        System.out.println(age[2]);
//        System.out.println(age[5]); //Array index out of bound error exception
//        System.out.println(age[11]); //index out of bound error exception

        // in java, array is always of statice size(lenbth),once delcraed and its memory alocatiom say an array of [5] length it's size can never be increase again

        // direct array declarationa and intilization directly :
//        String names[]=["raju","shyaam"]  // incoorect synaygx
        String names[]={"raju","shyaam","babu"};
//        System.out.println(names.length);

//        for (int i = 0; i < names.length; i++) { // classic for loop
//            System.out.println(names[i]);
//
//        }
        for(String element:names){ // for each loop -works for iterables
            System.out.println(element);
        }

    }
}
