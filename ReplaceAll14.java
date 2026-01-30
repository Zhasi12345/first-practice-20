// 14 - Replace All Vowels //

import java.util.*;

public class ReplaceAll14 {
    public static void main(String[] args) {
        ArrayList<String> words = new ArrayList<>(Arrays.asList(
                "Apple", "Orange", "Banana"
        ));

        for (int i = 0; i < words.size(); i++) {
            words.set(i, words.get(i).replaceAll("[AEIOUaeiou]", "*"));
        }

        System.out.println(words);
    }
}
