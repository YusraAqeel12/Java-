//Rotate array by K Steps 

import java.util.Arrays;

public class RotateArray {
    public static void reverse(int[] a, int start, int end) {
        while (start < end) {
            int temp = a[start];
            a[start] = a[end];
            a[end] = temp;
            start++;
            end--;
        }
    }

    public static void rotate(int[] a, int k) {
        int n = a.length;
        k = k % n; // handle if k > n

        // Step 1: Reverse whole array
        reverse(a, 0, n - 1);
        // Step 2: Reverse first k elements
        reverse(a, 0, k - 1);
        // Step 3: Reverse remaining n-k elements
        reverse(a, k, n - 1);
    }

    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4, 5, 6, 7};
        rotate(a, 3);
        System.out.println(Arrays.toString(a));
    }
}
