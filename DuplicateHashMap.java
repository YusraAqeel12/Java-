import java.util.HashMap;

public class DuplicateHashMap {
    public static void main(String[] args) {
        int[] arr = {5, 6, 6, 7, 5, 8, 8};

        HashMap<Integer, Integer> map = new HashMap<>();

        // Count occurrences without getOrDefault()
        for (int num : arr) {
            if (map.containsKey(num)) {
                map.put(num, map.get(num) + 1); // increase count
            } else {
                map.put(num, 1); // first time
            }
        }

        // Print duplicates
        for (int key : map.keySet()) {
            if (map.get(key) > 1) {
                System.out.print(key + " ");
            }
        }
    }
}