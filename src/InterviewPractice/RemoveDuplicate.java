package InterviewPractice;

import java.util.Arrays;

public class RemoveDuplicate {

	public static int[] removeDuplicateUnsorted(int[] arr) {

        int[] temp = new int[arr.length];
        int uniqueCount = 0;

        for (int i = 0; i < arr.length; i++) {

            boolean isDuplicate = false;

            for (int j = 0; j < uniqueCount; j++) {
                if (arr[i] == temp[j]) {
                    isDuplicate = true;
                    break;
                }
            }

            if (!isDuplicate) {
                temp[uniqueCount++] = arr[i];
            }
        }

        return Arrays.copyOf(temp, uniqueCount);
    }

    public static void main(String[] args) {

        int[] random = {4,2,7,2,1,4,9};
        System.out.println(Arrays.toString(removeDuplicateUnsorted(random)));
    }
}
