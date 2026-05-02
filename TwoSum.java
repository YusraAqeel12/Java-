//Program to return sum of two elements in an array such that they are equal to the key

public class TwoSum {
    public static void main(String[] args) {
        int a[] = {2, 7, 11, 15};
        int target = 9;
        int ans[] = new int[2];

        for (int i = 0; i < a.length; i++) {
            for (int j = i + 1; j < a.length; j++) {  // use j < a.length
                if (target == a[i] + a[j]) {
                    System.out.println("Target Found at indices: " + i + " , " + j);
                    ans[0] = i;
                    ans[1] = j;

                    // Print the result array
                    System.out.println("Answer array: [" + ans[0] + ", " + ans[1] + "]");
                    return;  // exit after finding first solution
                }
            }
        }

        System.out.println("No two sum solution found");
    }
}
