import java.util.*;

public class _18_Map_HashMap {
    public static void main(String[] args) {
        // Map interface doesnot extends Collection framework.
        // in java Map, elements are stored in key,value pair at a time, contrary to single value(element) in Collection's interfaces.
        // keys are always unique in map asssociated with a single value ,values can be duplicate.
        // HashMap(very imp.) class that is implementing Map interface,also it has O(1) i,e. constant T.C for all it's operations as just like HashSet , every keys ka hashCode banta hai (this way every key are stored uniquely ) in hashtable  and all elements are stored randomly instead of what order we provide through code.

        //<Key,Value > ka data type
        Map<String,String> map = new HashMap<>();

        // methods like add() not present in map just like other Collection interfaces as map not extends to Collection interface.
        map.put("us","United States");
        map.put("in","India");
        map.put("in","India"); // if duplicate key found the , the last one will be saved/updated with put() method but no dupplicates key.
        map.put("in2","India"); // allowed
        map.put("in","Indianaaaaaa"); // last key value will be updated
        map.putIfAbsent("in","Kashmir"); // only add key-value pair if the key is absent, in this case won't add as in key already present
        map.put("in3","India"); // allowed

        System.out.println(map);
        System.out.println(map.size());

        System.out.println(map.containsKey("in"));
        map.remove("us");
        map.replace("in","INDIAAAAA"); // if the key exists
        System.out.println(map);

        // NOTE : just like LinkedSet ,LinkedHashMap has 0(1) T.C for some operations and O(n) for some operations , also just like TreeSet ,TreeMap has O(log n) T.C for all operations.

        System.out.println(map.get("in2")); //returns the single value agaonst the key provided, else null if the key not present
         System.out.println(map.getOrDefault("in222","Yoyo")); //returns the single value agaonst the key provided,else given DefaultValue if the key not present

        Set<String> keySet = map.keySet(); // map.keySet() returns Set of all keys present presemt in the map , later we can use forEach loop on this to iterate the whole map to get it's coressponding values
        // OR in ArrayList casting as from set(one colection class convert/cast to another possible)
//        ArrayList<String> keySet = new ArrayList<String>(map.keySet()) ;
        System.out.println(keySet);

        Collection<String> values =  map.values(); //map.values() retuns collections not set bcoz not possible to put all values of say duplicate values in a set(coz set cannot contain duplicate item) hence retuns a collection.
        System.out.println(values);



    }
}
