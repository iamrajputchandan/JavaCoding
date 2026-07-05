package JavaInterview;

import java.util.Arrays;

public class RemoveDupFromSortedArray {
	
	public static int removeDuplicates(int[] arr) {
        if (arr.length == 0) return 0;

        int index = 1; // points to next unique position

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] != arr[i - 1]) {
                arr[index] = arr[i];
                index++;
            }
        }
        return index; // length of unique elements
    }

    public static void main(String[] args) {
        int[] arr = {1, 1, 2, 2, 2, 3};

        int k = removeDuplicates(arr);

        System.out.println("Length = " + k);
        System.out.print("Array result: ");

        for (int i = 0; i < k; i++) {
            System.out.print(arr[i] + " ");
        }

        System.out.println("\nFull array: " + Arrays.toString(arr));
    }
}