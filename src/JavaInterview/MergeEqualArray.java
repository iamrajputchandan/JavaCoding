package JavaInterview;

import java.util.Arrays;
import java.util.Scanner;

public class MergeEqualArray {
	
	public static void merge(int[] arr1, int[] arr2) {
		
		int[] mergedArray = new int[arr1.length+arr2.length];
		int[] mergedArray2 = new int[arr1.length+arr2.length];
		int j=0;
		for(int i=0; i<arr1.length;i++) {
			mergedArray[j] = arr1[i];
			mergedArray[j+1] = arr2[i];
			j=j+2;		
		}
		for(int k=0; k<arr2.length;k++) {
			mergedArray2[k] = arr1[k];
			mergedArray2[k+arr2.length] = arr2[k];
		}
		System.out.println(Arrays.toString(mergedArray));
		System.out.println(Arrays.toString(mergedArray2));
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter the array in the format 1,2,3#4,5,6");
		Scanner sc = new Scanner(System.in);
		String array = sc.next();
		sc.close();
		String[] splittedArray = array.split("#");
		String[] arr1str = splittedArray[0].split(",");
		int[] arr1 = new int[arr1str.length];
		for(int i=0;i<arr1str.length;i++) {
			arr1[i]= Integer.parseInt(arr1str[i]);
		}
		
		String[] arr2str = splittedArray[1].split(",");
		int[] arr2 = new int[arr2str.length];
		for(int i=0;i<arr2str.length;i++) {
			arr2[i]= Integer.parseInt(arr2str[i]);
		}
		
		System.out.println(Arrays.toString(arr1)+" "+Arrays.toString(arr2));
		MergeEqualArray.merge(arr1, arr2);
	}

}
