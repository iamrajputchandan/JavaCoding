package InterviewPractice;

import java.util.Arrays;

public class RemoveDuplicates {

    // 1️⃣ Function for Sorted Array
    public static int[] removeDuplicateSorted(int[] arr) {

        int n = arr.length;
        int count = 1;  // first element always unique

        // Count unique elements
        for (int i = 1; i < n; i++) {
            if (arr[i] != arr[i - 1]) {
                count++;
            }
        }

        int[] result = new int[count];

        result[0] = arr[0];
        int index = 1;

        for (int i = 1; i < n; i++) {
            if (arr[i] != arr[i - 1]) {
                result[index++] = arr[i];
            }
        }

        return result;
    }

    // 2️⃣ Function for Unsorted Array
    public static int[] removeDuplicateUnsorted(int[] arr) {

        int n = arr.length;
        int[] temp = new int[n];
        int count = 0;

        for (int i = 0; i < n; i++) {

            boolean isDuplicate = false;

            for (int j = 0; j < count; j++) {
                if (arr[i] == temp[j]) {
                    isDuplicate = true;
                    break;
                }
            }

            if (!isDuplicate) {
                temp[count++] = arr[i];
            }
        }

        int[] result = new int[count];

        for (int i = 0; i < count; i++) {
            result[i] = temp[i];
        }

        return result;
    }

    // Main Method
    public static void main(String[] args) {

        int[] sorted = {1,2,2,3,4,4,5};
        int[] unsorted = {4,2,7,2,1,4,9};

        int[] sortedResult = removeDuplicateSorted(sorted);
        int[] unsortedResult = removeDuplicateUnsorted(unsorted);

        System.out.println("Sorted Unique: " + Arrays.toString(sortedResult));
        System.out.println("Unsorted Unique: " + Arrays.toString(unsortedResult));
    }
}