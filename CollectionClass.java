package Collection;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
public class CollectionClass {
    public static void main(String[]args){
        List<Integer>list = new ArrayList<>();
        list.add(2);
        list.add(45);
        list.add(6);
              list.add(6);
                    list.add(6);
        list.add(10);
        list.add(57);
        list.add(7);
         list.add(7);
          list.add(7);
        System.out.println(list);
        System.out.println(Collections.min(list));
        System.out.println(Collections.max(list));
        System.out.println(Collections.frequency(list,7));
        Collections.sort(list);                                  
        System.out.println(list);
        Collections.sort(list,Comparator.reverseOrder());                                  
        System.out.println(list);
        
                                                
    }
    
}
