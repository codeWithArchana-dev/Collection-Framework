package Collection;

import java.util.HashSet;
import java.util.Set;
import java.util.LinkedHashSet;
import java.util.TreeSet;

public class SetExample {

    public static void main(String[] args) {
        //Set<Integer> obj = new HashSet<>();
            // Set<Integer> obj = new LinkedHashSet<>();
            Set<Integer> obj = new TreeSet<>();
        obj.add(67);
        obj.add(76);
        obj.add(40);
        obj.add(9);
        System.out.println(obj);

        System.out.println(obj.contains(8));
        obj.clear();
        System.out.println(obj);
    

    }

}
