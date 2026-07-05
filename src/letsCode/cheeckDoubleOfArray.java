package letsCode;

import java.util.Arrays;
import java.util.Scanner;

public class cheeckDoubleOfArray {
	
	public static boolean isDoublePresent(int[] arr) {
		
		boolean isPresent = false;
		for(int i=0; i<arr.length;i++) {
			for(int j=0;j<arr.length;j++) {
				if(arr[i]==2*arr[j]) {
					isPresent = true;
					break;
				}
			}
		}
		return isPresent;
		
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
		System.out.println(cheeckDoubleOfArray.isDoublePresent(array));
	}

}
