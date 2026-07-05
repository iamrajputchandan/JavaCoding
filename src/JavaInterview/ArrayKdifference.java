package JavaInterview;

import java.util.Arrays;
import java.util.Scanner;

//Given an array of integers, return all pairs whose absolute difference is exactly k. Provide the optimal time complexity approach.

public class ArrayKdifference {
	
	public static void findPairs(int array[], int k) {
		
		int length = array.length;
		for(int i=0; i<length; i++) {
			for(int j=0; j<length; j++) {
				if(i!=j && array[i]-array[j]==k) {
					System.out.println("The pairs are: "+array[i]+" "+array[j]);
				}
			}
		}
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the array\n");
		String num = sc.next();
		
		System.out.println("enter the value of K\n");
		int diff = sc.nextInt();
		String[] splittedArray = num.split(",");
		int[] array = new int[splittedArray.length];
		for(int i=0; i<splittedArray.length;i++) {
			array[i]= Integer.parseInt(splittedArray[i]);
		}
		System.out.println("The array is: "+Arrays.toString(array));
		ArrayKdifference.findPairs(array,diff);
		

	}

}
