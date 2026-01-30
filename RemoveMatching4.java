//  4 - Remove All Matching Elements  //

import java.util.*;

public class RemoveMatching4 {
    public static void main(String[] args) {
        ArrayList<String> fruits = new ArrayList<>(Arrays.asList(
                "Apple", "Banana", "Orange", "Banana"
        ));

        fruits.removeIf(fruit -> fruit.equals("Banana")); //removing all bananas

        System.out.println(fruits);
    }
}