package JavaInterview;

import java.util.Arrays;
import java.util.Scanner;

public class MergeArrays {
	
	public static void merge(int[]arr1, int[] arr2) {
		int k=0;
		int[] mergeArr = new int[arr1.length+arr2.length];
		for(int i=0; i<arr1.length;i++) {
			mergeArr[i]= arr1[i];
		}
		for(int j=arr1.length; j<mergeArr.length;j++) {
			mergeArr[j]= arr2[k];
			k++;
		}
		System.out.println(Arrays.toString(mergeArr));
	}
	
	public static void merge1(int[]arr1, int[] arr2) {
		int index=0;
		int[] mergeArr = new int[arr1.length+arr2.length];
		for (int val : arr1) {
			mergeArr[index++] = val;
		}
		for (int val : arr2) {
			mergeArr[index++] = val;
		}
		System.out.println(Arrays.toString(mergeArr));
	}
	
	public static void merge2(int[]arr1, int[] arr2) {
		int maxLen = Math.max(arr1.length, arr2.length);
		int[] mergeArr = new int[arr1.length + arr2.length];
		int index = 0;

		for (int i = 0; i < maxLen; i++) {
		    if (i < arr1.length) mergeArr[index++] = arr1[i];
		    if (i < arr2.length) mergeArr[index++] = arr2[i];
		}
		System.out.println(Arrays.toString(mergeArr));
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter the array");
		Scanner sc = new Scanner(System.in);
		String array = sc.next();
		sc.close();
		String[] splittedArray = array.split("#");
		String[] arrStr1 = splittedArray[0].split(",");
		String[] arrStr2 = splittedArray[1].split(",");
		int[] arr1 = new int[arrStr1.length];
		int[] arr2 = new int[arrStr2.length];
		for(int i=0; i<arrStr1.length;i++) {
			arr1[i] = Integer.parseInt(arrStr1[i]);
		}
		for(int j=0; j<arrStr2.length;j++) {
			arr2[j] = Integer.parseInt(arrStr2[j]);
		}
		
		System.out.println("Array1: "+Arrays.toString(arr1)+" Array2: "+Arrays.toString(arr2));
		MergeArrays.merge(arr1,arr2);
		MergeArrays.merge1(arr1,arr2);
		MergeArrays.merge2(arr1,arr2);
	}

}
