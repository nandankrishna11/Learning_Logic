package ARRAYS;

public class RightRotateByDPlace {
    public static void main(String[] args) {
        int[] arr = {4, 8, 2, 9, 7, 1, 3};
        int n = arr.length;
        int d = 3;

        d = d % n;   // Important if d > n

        int[] temp = new int[d];

        // Step 1: Store last d elements
        for (int i = 0; i < d; i++) {
            temp[i] = arr[n - d + i];
        }

        // Step 2: Shift remaining elements to right
        for (int i = n - d - 1; i >= 0; i--) {
            arr[i + d] = arr[i];
        }

        // Step 3: Copy temp elements to beginning
        for (int i = 0; i < d; i++) {
            arr[i] = temp[i];
        }

        // Print array
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}