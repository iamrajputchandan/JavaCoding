package letsCode;

import java.util.Arrays;
import java.util.Scanner;

public class NonDecreasingArray {
	
	public static void isNonDecreasing(int[] array) {
		
		boolean isNonDecreasing = false;
		boolean elementModified = false;
		int n = array.length;
		for(int i=0; i<n+1;i++) {
			for(int j=0; j<n-1;j++) {
				if(array[j]<array[j+1]) {
					isNonDecreasing = true;
				} else if(array[j]>array[j+1] && !elementModified) {
					if(array[n-1]<array[n-2]) {
					array[n-1] = array[n-2] +1;
					elementModified = true;
					} else {
						array[j] = array[j+1] -1;
						elementModified = true;
					}
					
				} else {
					isNonDecreasing = false;
					break;
				}
			}
		}
		System.out.println(isNonDecreasing);
		System.out.println("the modified array is: "+Arrays.toString(array));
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
		NonDecreasingArray.isNonDecreasing(array);
	}

}
