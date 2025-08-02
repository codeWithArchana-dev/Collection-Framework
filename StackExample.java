package Collection;

import java.util.Stack;

public class StackExample {

    public static void main(String[] args) {
        Stack<String> Animals = new Stack<>();
        Animals.push("Archana");
        Animals.push("Mukesh");
        Animals.push("Ram");
        Animals.push("Vimal");
        Animals.push("Rahul");
        System.out.println(Animals);
        System.out.println(Animals.peek());
        Animals.pop();
        System.out.println(Animals);
          System.out.println(Animals.peek());

    }
}
