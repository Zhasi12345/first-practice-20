// 18 - Find Second-Largest Element //

import java.util.*;

public class Find2Largest18 {
    public static void main(String[] args) {
        ArrayList<String> movies = new ArrayList<>(Arrays.asList(
                "Ben10", "Avatar", "H2O", "Titanic"
        ));

        movies.sort((a, b) -> b.length() - a.length());

        System.out.println(movies.get(1));
    }
}