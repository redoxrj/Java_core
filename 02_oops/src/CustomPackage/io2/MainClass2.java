package CustomPackage.io2;

import CustomPackage.io.Parent2; //package.package.class(location.class)

//import java.util.Scanner;
import java.util.*;

public class MainClass2 extends Parent2 {
    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
        Parent2 p1 = new Parent2();
        p1.name="yoyo";
//        p1.DOB="2001-12-29"; // not allowed // protected members are accessible ONLY via the child object, not via a parent reference.
        // so correct way,
        MainClass2 MainClass2Obj = new MainClass2();
        MainClass2Obj.DOB="2001-12-29"; // now accessbile //protected (not possible if extends keyword is not there)

    }
}
