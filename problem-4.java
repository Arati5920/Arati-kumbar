import java.util.*;

public class MultipleCounter {
    public static void main(String[] args) {
        int[] arr = {1, 2, 8, 9, 12, 46, 76, 82, 15, 20, 30};

        Map<Integer, Integer> map = new LinkedHashMap<>();

        for (int i = 1; i <= 9; i++) {
            map.put(i, 0);
        }

        for (int num : arr) {
            for (int key = 1; key <= 9; key++) {
                if (num % key == 0) {  // check multiple
                    map.put(key, map.get(key) + 1);
                }
            }
        }

        System.out.println(map);
    }
}
