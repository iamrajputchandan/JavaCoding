package letsCode;

import java.util.Scanner;

class longestMountain {

    public static int longestMount(int[] array) {
        int n = array.length;
        int maxLength = 0;

        int i = 1; // start from 1 because peak cannot be at index 0
        while (i < n - 1) {
            // Check if array[i] is a peak
            if (array[i] > array[i - 1] && array[i] > array[i + 1]) {
                int left = i - 1;
                int right = i + 1;

                // Move left while strictly decreasing
                while (left > 0 && array[left] > array[left - 1]) {
                    left--;
                }

                // Move right while strictly decreasing
                while (right < n - 1 && array[right] > array[right + 1]) {
                    right++;
                }

                // Update maxLength
                int currentLength = right - left + 1;
                maxLength = Math.max(maxLength, currentLength);

                i = right; // jump to the end of current mountain
            } else {
                i++;
            }
        }

        return maxLength;
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = scanner.nextInt();
        int[] array = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            array[i] = scanner.nextInt();
        }

        int result = longestMountain.longestMount(array);
        System.out.println("Length of the longest mountain subarray: " + result);
    }
}
