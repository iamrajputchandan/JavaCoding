package JavaInterview;

import java.util.Arrays;

public class SortArrayDescending {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {3,12,2,1,8,6,3};
		for(int i=0; i<arr.length; i++) {
			
			 boolean swapped = false;
			 
			for(int j=0; j<arr.length-1; j++) {
				if(arr[j]<arr[j+1]) {
					int temp = arr[j];
					arr[j] = arr[j+1];
					arr[j+1] = temp;
					
					swapped = true;
				}
			}
			if (!swapped) {
                break;
            }
		}
		System.out.println(Arrays.toString(arr));

	}

}
