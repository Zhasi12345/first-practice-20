//  3 - Count Occurrences  //

import java.util.*;

public class CountOccurrences {
    public static void main(String[] args) {
        ArrayList<String> foods = new ArrayList<>(Arrays.asList(
                "Pizza", "Burger", "Pizza", "Pasta", "Pizza"
        ));

        int count = 0;
        for (String food : foods) {
            if (food.equals("Pizza")) {
                count++;
            }
        }

        System.out.println(count);
    }
}