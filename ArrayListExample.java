package Collection;
import java.util.ArrayList;
import java.util.Collections;

public class ArrayListExample {
     public static void main(String[] args) {
        ArrayList<Integer>list = new ArrayList<Integer>();
        list.add(343);
        list.add(344);
        list.add(3436);
        list.add(34);
        list.add(3);
        System.out.println(list);
        //  System.out.println(list.size());
       
        //  System.out.println(list.set(0,99)); // Zero index pr 99 add ho jayega [99,344,3436,34,3] bich m element ko store krta hai

        // list.remove(2);  // 2nd index ka element delete ho jayega [99,344,34,3]

        // list.contains(3);    // it return true or false element is contained  true
          

      
        // get item at index
        // for(int i = 0;i<list.size();i++){
        //     System.out.print(list.get(i));
        // }
        // System.out.println();

        //  Collections.sort(list);
        //  System.out.println(list);


       ArrayList<Integer> newList = new ArrayList<>();
       newList.add(450);
       newList.add(60);

       list.addAll(newList);
       System.out.println(list);

        // System.out.println(list);
    // In ArrayList duplicate is allowed
        // ArrayList<String> Shop_cart = new ArrayList<>();
          // Shop_cart.add("car");
          // Shop_cart.add("bike");
          // Shop_cart.add("Honda");
          // Shop_cart.add("Lumbargini");
          //   Shop_cart.add("Lumbargini");
          //     Shop_cart.add("Lumbargini");
          // System.out.println(Shop_cart);

    }
    
}
