package Collection;

import java.util.Arrays;

public class ArrayClassExample {
    public static void main(String[] args) {
        int [] numbers={20,3,56,8,90,45,60};
        System.out.println(Arrays.binarySearch(numbers, 8));  // it tell index
        Arrays.sort(numbers);
        System.out.println(numbers);

        // for(int i:numbers){
        //     System.out.print(i+ " ");
        // }

        Arrays.fill(numbers,10);
        System.out.println(numbers);
    
}}
