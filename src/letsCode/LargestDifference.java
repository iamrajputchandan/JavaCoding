package letsCode;

import java.util.Arrays;
import java.util.Scanner;

public class LargestDifference {
	
	public static void largestDiff(int[] array) {
		
		int diff =0;
		for(int i=0; i<array.length-1;i++) {
			for(int j=0; j<array.length-1;j++) {
			if(array[j]>array[j+1]) {
			int temp = array[j];
			array[j] = array[j+1];
			array[j+1] = temp;
			}
			}
		}
		diff = array[array.length-1] - array[0];
		System.out.println(Arrays.toString(array));
		System.out.println("Difference: "+diff);
		System.out.println("The elements are: "+array[array.length-1]+" and "+array[0]);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Emter the array\n");
		Scanner sc = new Scanner(System.in);
		String arr = sc.next();
		String[] arrStr = arr.split(",");
		sc.close();
		int[] array = new int[arrStr.length];
		for(int i=0; i<arrStr.length;i++) {
			array[i] = Integer.parseInt(arrStr[i]);
		}
		System.out.println(Arrays.toString(array));
		LargestDifference.largestDiff(array);
	}

}
