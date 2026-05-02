//Java Program to remove duplicates from an array 
import java.util.Arrays;

public class RemoveDuplicate {
    public static void main(String[] args) {
        int array[] = {9, 7, 6,8,0,0, 9};
        int temp[] = new int[array.length];
        int index = 0;

        for (int i = 0; i < array.length; i++) {
            boolean duplicate = false;
// Check the current element against all previous elements in the array (from the start up to the one before it).
// i=0(Wont run) ; i=1 (runs once: j = 0) array[1] (9) with array[0] (9) ; i = 3 runs for j = 0, 1, 2 array[3] (6) with array[0] (9)
// array[3] (6) with array[1] (9)
// array[3] (6) with array[2] (7) (7 vs 9), (7 vs 9)
            for (int j = 0; j < i; j++) {
                if (array[i] == array[j]) {
                    duplicate = true;
                    break;
                }
            }
            if (!duplicate) {
                temp[index++] = array[i];
            }
        }

        // Copy only the unique elements
        int unique[] = Arrays.copyOf(temp, index);
        System.out.println("Array without duplicates: " + Arrays.toString(unique));
    }
}
