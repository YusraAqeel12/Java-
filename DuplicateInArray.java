//Find Duplicates in An Array

public class DuplicateInArray {
    public static void main(String[] args) {
        int array[] = {9, 8, 7, 6, 6, 8};

        System.out.println("Duplicate elements in the array are:");

        for (int i = 0; i < array.length; i++) {
            for (int j = i + 1; j < array.length; j++) {
                if (array[i] == array[j]) {
                    System.out.println(array[i]);
                    break; // stop after finding one duplicate of this number
                }
            }
        }
    }
}
