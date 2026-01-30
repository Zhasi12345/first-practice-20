// 1 - Merge Unique Elements  //

import java.util.*;

public class Main {
    public static void main(String[] args) {
        ArrayList<String> books1 = new ArrayList<>(Arrays.asList("Jamila", "Red Apple", "Frunze"));
        ArrayList<String> books2 = new ArrayList<>(Arrays.asList("Red Apple", "Harry Potter", "Frunze"));

        HashSet<String> uniqueBooks = new HashSet<>(); // creating uniqueBooks
        uniqueBooks.addAll(books1);
        uniqueBooks.addAll(books2);

        System.out.println(uniqueBooks);
    }
}