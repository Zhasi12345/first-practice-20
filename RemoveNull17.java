// 17 - Remove Null Values //

import java.util.*;

public class RemoveNull17 {
    public static void main(String[] args) {
        ArrayList<String> students = new ArrayList<>(Arrays.asList(
                "Aidar", null, "Aisuluu", null
        ));

        students.removeIf(name -> name == null);

        System.out.println(students);
    }
}
