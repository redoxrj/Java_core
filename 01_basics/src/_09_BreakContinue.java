public class _09_BreakContinue {
    public static void main(String[] args) {
        for (int i = 0; i < 20; i++) {

            if(i==2 || i==9) continue; // skip this itertaion // nicehy ka kuch bhi execute mat karo
            if(i>=15) break; // seedhi loop se bahar

            System.out.println("take this gift: "+i);

        }
    }
}
