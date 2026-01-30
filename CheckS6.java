//  6 - Check Sublist Presence //

import java.util.*;

public class CheckS6 {
    public static void main(String[] args) {
        ArrayList<String> sports = new ArrayList<>(Arrays.asList(
                "Football", "Tennis", "Basketball"
        ));

        ArrayList<String> asSports = new ArrayList<>(Arrays.asList(
                "Football", "Tennis"
        )); // Another Smaller Arraylist of Sports

        System.out.println(sports.containsAll(asSports));
    }
}