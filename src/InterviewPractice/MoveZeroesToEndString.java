package InterviewPractice;

import java.util.Arrays;

public class MoveZeroesToEndString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "10203400708";
		char[] arr = str.toCharArray();
		int[] resultArr = new int[arr.length];
		int index =0;
		for(int i=0; i<arr.length; i++) {
			if(arr[i]!='0') {
				resultArr[index++]=arr[i] -'0';
				
				/* other ways are:
				 * resultArr[index++]=Character.getNumericValue(arr[i]);
				 * resultArr[index++]=Integer.parseInt(String.valueOf(arr[i]));
				 */
			}
		}
		System.out.println(Arrays.toString(resultArr));
	}

}
