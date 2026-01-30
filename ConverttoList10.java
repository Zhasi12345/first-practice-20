// 10 = Convert Array to ArrayList //

import java.util.*;

public class ConverttoList10 {
    public static void main(String[] args) {
        Integer[] numbers = {1, 2, 3, 4};

        ArrayList<Integer> numberList = new ArrayList<>(Arrays.asList(numbers));

        System.out.println(numberList);
    }
}

