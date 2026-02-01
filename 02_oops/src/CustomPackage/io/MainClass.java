package CustomPackage.io;

public class MainClass {
    public static void main(String[] args) {
        // package are like directoories/folders to stored related data(java classes,interfaces etc.)
        // package are like diffrent homes here io and io2
        // inside each package there will be home members i.e, class
        // import statemnt will always be there is case a class is imported cross package(differnet packages)
        // access modifiers are way to control accessibility of variables ,methods ,interfaces and classes etc. between diffrnet clasees and differnt pcakages.
        // 4 types :
        // 1. public -> global anyone can access anything(entitty) from any package eg->ghar ka chbootra
        // 2 .private -> only that class can access that enitity where it is defined(package.class) -->each class(family member) smartphone
        // 3.default -> if no access modified is explictely writted/defined,is treated as defualt (only same pakcage containing class's can access from each other) ->eg all family mmebers in a single home(each other)
        //4 protected -> only child can access it's parent entity no matter where the location(package is)

        Parent2 p1 = new Parent2();
        p1.name="Rajnish";
        //        p1.smartphone="nokia"; // not allowed since ptivate acess
        p1.age=43; // access coz defualt type in same package
        p1.DOB="2001-12-29"; // access //protected

    }
}
