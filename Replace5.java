//  5 - Replace All Elements  //

import java.util.*;

public class Replace5 {
    public static void main(String[] args) {
        ArrayList<String> colors = new ArrayList<>(Arrays.asList(
                "Red", "Blue", "Green"
        ));

        Collections.fill(colors, "Black");

        System.out.println(colors);
    }
}