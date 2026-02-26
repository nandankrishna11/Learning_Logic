package ARRAYS;

public class RemoveDuplicateFromSorted {
    public static void main(String[] args) {

        int[] arr = {7,2,4,5,6,7,2,9,1,10};

        // Step 1: Sort the array
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] > arr[j]) {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }

        // Step 2: Remove duplicates (Two pointer technique)
        int i = 0;
        for (int j = 1; j < arr.length; j++) {
            if (arr[i] != arr[j]) {
                i++;
                arr[i] = arr[j];
            }
        }

        // Step 3: Print only unique elements
        System.out.println("Sorted array without duplicates:");
        for (int k = 0; k <= i; k++) {
            System.out.print(arr[k] + " ");
        }
    }
}