// 11 - Find Common Elements

import java.util.*;

public class FindCommon11 {
    public static void main(String[] args) {
        ArrayList<String> c1 = new ArrayList<>(Arrays.asList("USA", "Kyrgyzstan", "Russia"));
        ArrayList<String> c2 = new ArrayList<>(Arrays.asList("Russia", "Germany", "USA"));

        ArrayList<String> common = new ArrayList<>();

        for (String country : c1) {
            if (c2.contains(country)) {
                common.add(country);
            }
        }

        System.out.println(common);
    }
}