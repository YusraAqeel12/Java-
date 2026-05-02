import java.util.Arrays;
public class RemoveElement {
    public static void main(String[] args) {
        int[] arr = {5, 6, 7, 8};
        int indexToDelete = 2;
        int[] newArr = new int[arr.length - 1];
        for (int i = 0, j = 0; i < arr.length; i++) {
            if (i == indexToDelete) {
                continue;           // skip the deleted element
            }
            newArr[j++] = arr[i];   // copy rest
        }
        System.out.println(Arrays.toString(newArr));
    }
}
