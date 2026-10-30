public class _12_Arrays_2 {
    public static void main(String[] args) {
//        // sum of all elemeys in array
//        int nums[] ={1,2,3,4,5};
//        int sum=0;
//
//        for(int element:nums){
//            sum+=element;
//        }
//        System.out.println(sum);

        //find the smallest number in an array
        int nums[] ={12,34,4,5,6,1,4,55,0,-1};

//        int min=0;
        int min=Integer.MAX_VALUE; //2*10^9 // max holdig cpaciaty integar

        for(int element : nums){
            if(element<min) min=element;
        }
        System.out.println(min);



    }
}
