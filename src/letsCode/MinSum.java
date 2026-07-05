package letsCode;

import java.util.Arrays;
import java.util.Scanner;

public class MinSum {
	
	public static int findMinSum(int[] array) {
		
		int min=Integer.MAX_VALUE;
		int[] sum = new int[array.length];
		int totalSum=0;
		
		//calculating the total sum of the array
		for(int i=0; i<array.length; i++) {
			totalSum = totalSum+array[i];
		}

		for(int i=0; i<array.length;i++) {
			//subtracting one element value one by one from the total sum after each iteration
			sum[i] = totalSum -array[i] ;
		}
		//printing sum
		for(int i=0;i<sum.length;i++) {
			System.out.println(sum[i]);
		}
		
		//finding minimum sum
		for(int i=0;i<sum.length;i++) {
			if(sum[i]<min) {
				min = sum[i];
			}
		}
		return min;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter an array separated by comma\n");
		Scanner sc = new Scanner(System.in);
		String arr= sc.next();
		sc.close();
		String[] arrStr = arr.split(",");
		int[] array = new int[arrStr.length];
		for(int i=0;i<arrStr.length;i++) {
			array[i] = Integer.parseInt(arrStr[i]);
		}
		System.out.println("The array is: "+Arrays.toString(array));
		System.out.println("The minimum sum: "+MinSum.findMinSum(array));
	}

}
