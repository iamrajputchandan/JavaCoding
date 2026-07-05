package letsCode;

import java.util.Arrays;
import java.util.Scanner;

public class IdenticalArray {
	
	public static boolean isEqual(int[] a1, int[]a2) {
		
		boolean isEq =false;
		for(int i=0;i<a1.length;i++) {
			if(a1.length == a2.length) {
				if(a1[i]==a2[i]) {
					isEq = true;
				} else {
					isEq = false;
					break;
				}
			} else {
				isEq = false;
			}
			
		}
		return isEq;
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter the two arrays like 1,2,3#4,5,6\n");
		Scanner sc = new Scanner(System.in);
		String arr = sc.next();
		sc.close();
		String[] splittedArray = arr.split("#");
		String[] arrStr1 = splittedArray[0].split(",");
		String[] arrStr2 = splittedArray[1].split(",");
		int[] arr1 = new int[arrStr1.length];
		int[] arr2 = new int[arrStr2.length];
		for(int i=0; i<arrStr1.length;i++) {
			arr1[i] = Integer.parseInt(arrStr1[i]);
		}
		for(int i=0; i<arrStr2.length;i++) {
			arr2[i] = Integer.parseInt(arrStr2[i]);
		}
		System.out.println("Array1: "+Arrays.toString(arr1)+"\nArray2: "+Arrays.toString(arr2)+"\nAre the arrays equal?: "+IdenticalArray.isEqual(arr1, arr2));

	}

}
