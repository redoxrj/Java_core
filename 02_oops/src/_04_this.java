public class _04_this {
    public static void main(String[] args) {
        Complex2 c1 = new Complex2(4,99.99);
        System.out.println("c1 " + c1);
        System.out.println(c1.a);
        System.out.println(c1.b);
    }
}

class  Complex2{
    int a; double b;

    @Override
    public String toString() {
        return "Complex2{" +
                "a=" + a +
                ", b=" + b +
                '}';
    }

    public Complex2(int a , double b){
        System.out.println(this);
//        a=a;  // confusion here so, this is used
//        b=b;
        this.a =a;
        this.b =b;
        this.hello();
        // this yaani jis
        // jis instance/object ne this ko call kiya hai us instance ke props and methods ke access ke liye
        // this current object ko refrnece krta hai uske propertiers/methods ko
        // this keyword is used to remove ambiguity
    }

    void hello(){
        System.out.println("hello jii" +a);
    }

}
