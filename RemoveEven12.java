// 12 - Remove Even-Length Strings //

import java.util.*;

public class RemoveEven12 {
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>(Arrays.asList(
                "Zhasmin","Aruuke", "Rania", "Kutman"
        ));

        names.removeIf(name -> name.length() % 2 == 0);

        System.out.println(names);
    }
}
