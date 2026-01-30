// 7 - Find Index of Element //

import java.util.*;

public class FindIndex7 {
    public static void main(String[] args) {
        ArrayList<String> flowers = new ArrayList<>(Arrays.asList(
                "Rose", "Lily", "Rose", "Tulip"
        ));

        System.out.println(flowers.indexOf("Rose"));
        System.out.println(flowers.lastIndexOf("Rose"));
    }
}
