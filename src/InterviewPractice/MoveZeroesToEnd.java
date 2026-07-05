package InterviewPractice;

import java.util.Arrays;

public class MoveZeroesToEnd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {1,0,2,0,3,4,0,0,7,0,8};
		int[] resultArr = new int[arr.length];
		int index =0;
		for(int i=0; i<arr.length; i++) {
			if(arr[i]!=0) {
				resultArr[index++]=arr[i];
			}
		}
		System.out.println(Arrays.toString(resultArr));
	}

}
