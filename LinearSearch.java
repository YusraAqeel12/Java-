public class LinearSearch {
    public static void main(String[] args) {
        int[] array = {5, 6, 7, 8, 9};
        int target = 6;
        boolean found = false;

        for (int i = 0; i < array.length; i++) {
            if (array[i] == target) {
                System.out.println("Element Found");
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Element Not Found");
        }
    }
}

