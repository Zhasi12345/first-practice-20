// 8 - Remove Duplicates //

import java.util.*;

public class RemoveDub8 {
    public static void main(String[] args) {
        ArrayList<String> animals = new ArrayList<>(Arrays.asList(
                "Cat", "Dog", "Cat", "Bird", "Dog", "Crocodile"
        ));

        HashSet<String> uniqueAnimals = new HashSet<>(animals);
        animals.clear();
        animals.addAll(uniqueAnimals);

        System.out.println(animals); // :>
    }
}