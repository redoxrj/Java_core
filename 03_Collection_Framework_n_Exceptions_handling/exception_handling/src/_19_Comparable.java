import java.util.*;

class CustomAgeSortingCompartor implements Comparator<Animal> {

//        public  int compareTo(Animal o1 ,Animal o2){
//            return  0;
//        }
@Override
public int compare(Animal o1, Animal o2) {
    return o1.age -o2.age;
}

}

public class _19_Comparable {

    public static void main(String[] args) {


        ArrayList<Animal> dog = new ArrayList<>(); // ArrayList of generics type Animal(custom class's  custom object) same as we used before in Set with custom class's  custom object.

        Animal a1 = new Animal(4,"Tommy",23);
        Animal a2 = new Animal(2,"Leo",12);
        Animal a3 = new Animal(3,"Sam",45);
        Animal a4 = new Animal(1,"Cattu",36);
        Animal a5 = new Animal(1,"Aattu",36);

        dog.add(a1);
        dog.add(a2);
        dog.add(a3);
        dog.add(a4);
        dog.add(a5);

        System.out.println(dog); // priinted in exact the same order we given to the ArrayList
        // Now to sort custom objects , we need to provide explicit custom sorting logic/behavior for objects , to achive this java Comparable and Comparators interfaces help.
        // n log n T.C for these sorting alogorithms.

//        dog.sort(); // cannot work without defined given comparator
//        Collections.sort(dog); // to use this we have to make dog object's Class i,.e Animal Comparable in it's class's defintion by implenemting Comparable interface and its mandatory public int compareTo method.
        // NOTE : Collection is a interface while Collections is a class.

        // suppose there is chnage in sorting logic/add another factor we have to chnage in class definition toCompare method which is not feasinle everytime we want our own cutom sorting logic anytime. So we use Comparator interface most of times instead of making class Comparable using Comparable interface and writing fixed/static logic there.
        // just pass custom comparator in the second argument
//        Collections.sort(dog, new CustomAgeSortingCompartor()); // OR
//        Collections.sort(dog, new Comparator<Animal>() {  // OR
//            @Override
//            public int compare(Animal o1, Animal o2) {
//                return o1.age-o2.age;
//            }
//        });
        // since Comparator interface is a fucntional interface ,ie.c interface with just/atmost 1 abstract method , and above is an anonymous class so we can lamda expression easily.
//        Collections.sort(dog,(o1,o2)->o1.age-o2.age);
        Collections.sort(dog,(o1,o2)->{
            if(o1.age ==o2.age){
                return o1.name.compareTo(o2.name);
            }
//            return o1.age -o2.age;
            return Integer.compare(o1.age, o2.age); // more safe so that int data type cannot ovverlflow in large digits.
        });

        System.out.println(dog);

        int[][] arr ={ // sort 2-d array on the basis of first element of each array 1st column
                {4,2,3},
                {3,2,3},
                {5,2,3}
        };

        // Arrays class sort() method, pass array in the first agrs
        Arrays.sort(arr,(arr1,arr2)->{
            return arr1[0] -arr2[0];
        });

//        System.out.println(arr);
        for(int[] array : arr){ // for each int[] type ka array in arr
            for(int e : array ){ // for each int type ka e in array
                System.out.print(e + " ,");
            }
            System.out.println();

        }

    }
}


class Animal implements Comparable<Animal> {
    int age;
    String name;
    int weight ;

    Animal(int age,String name,int weight){
        this.age=age;
        this.name=name;
        this.weight=weight;
    }

    @Override
    public String toString() {
        return "Animal{" +
                "age=" + age +
                ", name='" + name + '\'' +
                ", weight=" + weight +
                '}' + "\n";
    }

    @Override
    public int compareTo(Animal that) { // this(current object jisney method call kiya h)  compares with that(another object) ,similar to .equals() meyhod of Object override method
//        return 0;  // by defualt 0 return hota iss method se
        if(this.age == that.age){ // if age equals then name 2nd factor
            return this.name.compareTo(that.name); // compareTo() is a String in-built method since name is String so method can apply,this method also returns int so same rule follows(dictionary wise asending order by  default natural order)
        }
        return this.age - that.age; // must return >0(positive integar) or <0(negative integar) or 0  ,
        // in this case between two objects this.age - that.age  > 0 that means curent object ka age is greather tha another(comparable) object ka age so sorting follows natually order(ascending order in case if integars)
        // agar 2 members/elements ko compare krle using a custom logic toh poori members compare ho jaayenegy
        // here if this compareTo() method returns >0 ,i.e positive means current object(this) > another object(that)
        // here <0 ,i.e positive means current object(this) < another object(that)
        // here =0 ,i.e positive means current object(this) = another object(that)
    }
}