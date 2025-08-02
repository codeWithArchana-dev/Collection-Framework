package Collection;

import java.util.HashSet;

// hashSet m duplicate value not allowed
public class HashSetExample {

    public static void main(String[] args) {
        HashSet<String> shop_cart = new HashSet<>();
        shop_cart.add("car");
        shop_cart.add("car");
        shop_cart.add("bike");
        shop_cart.add("car");
        shop_cart.add("Scooty");
        shop_cart.add("Scooty");
        shop_cart.add("car");
        System.out.println(shop_cart);

    }
}
