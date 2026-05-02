/* Write a Java program to rearrange the elements of an array so that all even numbers appear
   before all odd numbers, while maintaining no particular order within each group. */

public class ArraySortEven {
    public static void main(String[] args) {
        int[] a = {5, 6, 7, 8, 9, 0};

        int nextEven = 0;  // position where the next even should go

        for (int i = 0; i < a.length; i++) {
            if (a[i] % 2 == 0) {  // if it's even
                // swap a[i] with a[nextEven]
                int temp = a[nextEven];
                a[nextEven] = a[i];
                a[i] = temp;

                nextEven++;
            }
        }

        // Print result
        for (int num : a) {
            System.out.print(num + " ");
        }
    }
}
/*Iteration 1 → i = 0

array[i] = 5

5 % 2 == 1 → odd number
➡️ Condition false, nothing changes.

Array: [5, 6, 7, 8, 9, 0]
first: 0

Iteration 2 → i = 1

array[i] = 6

6 % 2 == 0 → even number
➡️ Condition true → swap with array[first]

Swap:

temp = array[first] = array[0] = 5

array[first] = array[i] = 6

array[i] = temp = 5

first++ → first = 1

Array now: [6, 5, 7, 8, 9, 0]
first: 1

Iteration 3 → i = 2

array[i] = 7

7 % 2 == 1 → odd
➡️ No swap

Array: [6, 5, 7, 8, 9, 0]
first: 1

Iteration 4 → i = 3

array[i] = 8

8 % 2 == 0 → even
➡️ Condition true → swap with array[first]

Swap:

temp = array[first] = array[1] = 5

array[first] = array[i] = 8

array[i] = 5

first++ → first = 2

Array now:
[6, 8, 7, 5, 9, 0]
first: 2

Iteration 5 → i = 4

array[i] = 9

9 % 2 == 1 → odd
➡️ No swap

Array: [6, 8, 7, 5, 9, 0]
first: 2

Iteration 6 → i = 5

array[i] = 0

0 % 2 == 0 → even
➡️ Condition true → swap with array[first]

Swap:

temp = array[first] = array[2] = 7

array[first] = array[i] = 0

array[i] = temp = 7

first++ → first = 3

Final Array:
[6, 8, 0, 5, 9, 7]
first: 3

✔ Final Output
[6, 8, 0, 5, 9, 7] */