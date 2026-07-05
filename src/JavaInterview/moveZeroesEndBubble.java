package JavaInterview;

import java.util.Arrays;

public class moveZeroesEndBubble {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {3,7,0,10,0,13,0,4,9};
		
		for(int i=0; i<arr.length; i++) {
			for(int j=0; j<arr.length-1; j++) {
				if(arr[j]==0) {
					int temp = arr[j];
					arr[j] = arr[j+1];
					arr[j+1] = temp;
				}
			}
		}
		System.out.println(Arrays.toString(arr));

	}

}
