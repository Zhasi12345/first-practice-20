// 20 - Create Nested ArrayList //

import java.util.*;

public class CreateNested20 {
    public static void main(String[] args) {
        ArrayList<ArrayList<String>> departments = new ArrayList<>();

        ArrayList<String> it = new ArrayList<>(Arrays.asList("Adyr", "Lili"));
        ArrayList<String> hr = new ArrayList<>(Arrays.asList("Mili", "Suluu"));

        departments.add(it);
        departments.add(hr);

        for (ArrayList<String> dept : departments) {
            System.out.println(dept);
        }
    }
}