package letsCode;

import java.util.Arrays;
import java.util.Scanner;

public class PrintClosest {
	
	public static void closestAgeSum(int[] array) {
		int len = array.length;
		int teacherAge = array[len-1];
		int sum=0;
		int max =0;
		int s1=0;
		int s2=0;
		for(int i=0; i<len-1;i++) {
			for(int j=0; j<len-1; j++) {
				if(i!=j) {
					sum = array[i]+array[j];
					if(sum<teacherAge && sum>max) {
						max = sum;
						s1 = array[i];
						s2 = array[j];
					}
				}
			}
		}
		System.out.println("the maximum age: "+max+"\nstudent 1: "+s1+"\nstudent 2: "+s2);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter the ages separated by comma\n");
		Scanner sc = new Scanner(System.in);
		String array = sc.next();
		String[] arrayStr = array.split(",");
		int[] ages = new int[arrayStr.length];
		for(int i=0; i<arrayStr.length;i++) {
			ages[i] = Integer.parseInt(arrayStr[i]);
		}
		System.out.println(Arrays.toString(ages));
		PrintClosest.closestAgeSum(ages);
	}

}
