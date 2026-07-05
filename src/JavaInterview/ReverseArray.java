package JavaInterview;

import java.util.Arrays;
import java.util.Scanner;

public class ReverseArray {
	
	public static int[] reverse(int[] array) {
		
		int[] reversedArray = new int[array.length];
		int j=0;
		for(int i=array.length-1; i>=0;i--) {
			reversedArray[i]= array[j];
			j++;
		}
		return reversedArray;
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter an array separated by comma\n");
		Scanner sc = new Scanner(System.in);
		String arr = sc.next();
		sc.close();
		String[] splittedArr = arr.split(",");
		int[] array = new int[splittedArr.length];
		for(int i=0;i<splittedArr.length;i++) {
			array[i]= Integer.parseInt(splittedArr[i]);
		}
		System.out.println(Arrays.toString(array));
		System.out.println(Arrays.toString(ReverseArray.reverse(array)));
	}

}
