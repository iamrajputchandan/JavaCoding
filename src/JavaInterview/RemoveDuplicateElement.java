package JavaInterview;

import java.util.Arrays;
import java.util.Scanner;

public class RemoveDuplicateElement {
	
	public static int[] removeDuplicates(int[] arr) {
        int n = arr.length;

        // Temporary array with max possible size = n
        int[] temp = new int[n];

        int j = 0;  // ✅ index for the next unique element (starts at 0)

        for (int i = 0; i < n; i++) {
            boolean alreadyExists = false;

            // check if arr[i] is already stored in temp[0..j-1]
            for (int k = 0; k < j; k++) {
                if (arr[i] == temp[k]) {
                    alreadyExists = true;
                    break;
                }
            }

            // if not found, add it
            if (!alreadyExists) {
                temp[j++] = arr[i];  // store element, then increase j
            }
        }

        // copy unique elements into result array of correct size
        return Arrays.copyOf(temp, j);
    }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter the array\n");
		Scanner sc = new Scanner(System.in);
		String arr = sc.next();
		sc.close();
		String[] splittedArray = arr.split(",");
		int[] array = new int[splittedArray.length];
		for(int i=0; i<splittedArray.length;i++) {
			array[i]= Integer.parseInt(splittedArray[i]);
		}
		System.out.println("The array is: "+Arrays.toString(array));
		System.out.println(Arrays.toString(RemoveDuplicateElement.removeDuplicates(array)));
		
		int[] uniqueArr = removeDuplicates(array);
		int lastIndex = uniqueArr.length - 1;
        System.out.println("Last index of new array = " + lastIndex);
        System.out.println("Last element            = " + uniqueArr[lastIndex]);
	}

}
