// 13 - Find Smallest Element //

import java.util.*;

public class FindSmall13 {
    public static void main(String[] args) {
        ArrayList<String> songs = new ArrayList<>(Arrays.asList(
                "La-La-La", "Talasym", "Diamond"
        ));

        String shortest = songs.get(0);

        for (String song : songs) {
            if (song.length() < shortest.length()) {
                shortest = song;
            }
        }

        System.out.println(shortest);
    }
}