import java.util.ArrayList;
import java.util.List;

public class DuplicateArrayList {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("Apple");
        list.add("Banana");
        list.add("Apple");
        list.add("Mango");
        list.add("Banana");
        list.add("Grapes");

        List<String> duplicates = new ArrayList<>();

        //list.get(i).equals(list.get(j)) → checks if two elements are equal.

//!duplicates.contains(list.get(i)) → makes sure we don’t add the same duplicate twice.

        for (int i = 0; i < list.size(); i++) {
            for (int j = i + 1; j < list.size(); j++) {
                if (list.get(i).equals(list.get(j)) && !duplicates.contains(list.get(i))) {
                    duplicates.add(list.get(i));
                }
            }
        }

        System.out.println("Original List: " + list);
        System.out.println("Duplicate Elements: " + duplicates);
    }
}
