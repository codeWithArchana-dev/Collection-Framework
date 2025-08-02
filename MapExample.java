package Collection;

import java.util.Map;
import java.util.TreeMap;
public class MapExample {

    public static void main(String[] args) {
        // Map<String, Integer> obj = new HashMap<>();
         Map<String, Integer> obj = new TreeMap<>();
        obj.put("One", 1);
        obj.put("two", 2);
        obj.put("Three", 3);
        obj.put("Four", 4);
        obj.put("Five", 5);
        // obj.put("Five", 10);  // value ko override kr diya
        System.out.println(obj);

        if(!obj.containsKey("five")){
            obj.put("five",50);
               System.out.println(obj);
        }

        System.out.println(obj.containsValue(4));
        System.out.println(obj.isEmpty());

        for(Map.Entry<String,Integer>ele:obj.entrySet()){ // forEach
            System.out.println(ele);
        }

        System.out.println(obj.remove("two"));

     
    }

}
