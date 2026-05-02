import java.util.Arrays;

public class BubbleSort {

    public static void main(String[] args) {
        int array[] = {7,5,9,6};
//n-1 is used , 5iterations willbe there q kai last interation tak elements sorted hojaatay hain
//jab hum i=0 ,i< n likhtay hain toh n tak iteration chalti hain        
for (int i = 0; i < array.length - 1; i++) {
            // Inner loop should run until array.length - 1 - i
            // This is because with each outer loop iteration, the largest element gets bubbled to the end
            //j < array.length - 1 - i last i elements are already in correct position so no need to sort them
            for (int j = 0; j < array.length - 1 - i; j++) {
                // Correct condition to compare adjacent elements

                if (array[j] > array[j + 1]) {
                    // Swap the elements
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
            }
        }

        // Print the sorted array
        System.out.println(Arrays.toString(array));
    }
}
// Adjacent elements ko compare karingay aur agar order sahi nahi hai toh swap karingay
// her iterations mai largest element end mai chala jaai gaa
//
/*

Inner loop: j < 3 → j = 0, 1, 2

🔹 Iteration 1.1 → (i = 0, j = 0)

Compare:

array[0] = 7  
array[1] = 5


Check: 7 > 5 → YES → swap

After swap:

[5, 7, 9, 6]

🔹 Iteration 1.2 → (i = 0, j = 1)

Compare:

array[1] = 7  
array[2] = 9


Check: 7 > 9 → NO SWAP

Array stays:

[5, 7, 9, 6]

🔹 Iteration 1.3 → (i = 0, j = 2)

Compare:

array[2] = 9  
array[3] = 6


Check: 9 > 6 → YES → swap

After swap:

[5, 7, 6, 9]


✨ End of Pass 1:
Largest element 9 is now at correct final position.

🟦 PASS 2 (i = 1)

Inner loop: j < 2 → j = 0, 1

🔹 Iteration 2.1 → (i = 1, j = 0)

Compare:

array[0] = 5  
array[1] = 7


Check: 5 > 7 → NO

Array stays:

[5, 7, 6, 9]

🔹 Iteration 2.2 → (i = 1, j = 1)

Compare:

array[1] = 7  
array[2] = 6


Check: 7 > 6 → YES → swap

After swap:

[5, 6, 7, 9]


✨ End of Pass 2:
Second largest element 7 is now at its correct position.

🟦 PASS 3 (i = 2)

Inner loop: j < 1 → j = 0

🔹 Iteration 3.1 → (i = 2, j = 0)

Compare:

array[0] = 5  
array[1] = 6


Check: 5 > 6 → NO

Array stays:

[5, 6, 7, 9]


✨ End of Pass 3:
Array is sorted.

🟩 FINAL SORTED ARRAY
[5, 6, 7, 9]

⭐ FULL ITERATION TABLE
Pass	i	j	Compared	Swap?	Result
1	0	0	7 & 5	✓	[5, 7, 9, 6]
1	0	1	7 & 9	✗	[5, 7, 9, 6]
1	0	2	9 & 6	✓	[5, 7, 6, 9]
2	1	0	5 & 7	✗	[5, 7, 6, 9]
2	1	1	7 & 6	✓	[5, 6, 7, 9]
3	2	0	5 & 6	✗	[5, 6, 7, 9] */