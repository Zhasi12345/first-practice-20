//  16 - Rotate Elements //

import java.util.*;

public class Rotate16 {
    public static void main(String[] args) {
        ArrayList<String> days = new ArrayList<>(Arrays.asList(
                "Mon", "Tue", "Wed", "Thu", "Fri"
        ));

        Collections.rotate(days, 2);

        System.out.println(days);
    }
}