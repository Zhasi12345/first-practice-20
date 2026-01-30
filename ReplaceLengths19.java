// 19 - Replace Elements with Lengths //

import java.util.*;

public class ReplaceLengths19 {
    public static void main(String[] args) {
        ArrayList<String> fruits = new ArrayList<>(Arrays.asList(
                "Apple", "Banana", "Kiwi"
        ));

        ArrayList<Integer> lengths = new ArrayList<>();

        for (String f : fruits) {
            lengths.add(f.length());
        }

        System.out.println(lengths);
    }
}