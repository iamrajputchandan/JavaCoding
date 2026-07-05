package InterviewPractice;

import java.util.Arrays;

public class RemoveDuplicateBestMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {4,2,7,2,1,4,9};
		boolean[] isDuplicate = new boolean[arr.length];
		for(int i=0; i<arr.length; i++) {
			if(isDuplicate[i]) {
				continue;
			}
			for(int j=i+1; j<arr.length; j++) {
				if(arr[i]==arr[j]) {
					isDuplicate[j]=true;
				}
			}
		}
		int index = 0;
        for (int i = 0; i < arr.length; i++) {
            if (!isDuplicate[i]) {
                arr[index++] = arr[i];
            }
        }
        int[] result = Arrays.copyOf(arr, index);
		System.out.println(Arrays.toString(result));
	}

}
