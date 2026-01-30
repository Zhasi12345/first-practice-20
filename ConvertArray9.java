// 9 - Convert Arraylist to Array //

import java.util.*;

public class ConvertArray9 {
    public static void main(String[] args) {
        ArrayList<String> cities = new ArrayList<>(Arrays.asList(
                "Bishkek", "Osh", "Toktogul"
        ));

        String[] cityArray = cities.toArray(new String[0]);

        System.out.println(Arrays.toString(cityArray));
    }
}