//  2 - Find Maximum Element  //

import java.util.*;

public class FindMax2 {
    public static void main(String[] args) {
        ArrayList<String> movies = new ArrayList<>(Arrays.asList(
                "Up", "Batman", "SuperMan", "Avatar"
        ));

        String longest = movies.get(0);

        for (String movie : movies) {
            if (movie.length() > longest.length()) {
                longest = movie;
            }
        }

        System.out.println(longest);
    }
}