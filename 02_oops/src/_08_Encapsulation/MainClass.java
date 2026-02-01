package _08_Encapsulation;

public class MainClass {
    public static void main(String[] args) {
        Person p1 = new Person();
//        p1.age =40;  // not allowed dirrectly as it is private
        p1.setAge(40);
//        System.out.println(p1.age); // not allowed also
        System.out.println(p1.getAge());
    }
}
