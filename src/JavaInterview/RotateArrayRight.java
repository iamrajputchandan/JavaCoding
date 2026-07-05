package JavaInterview;

import java.util.Arrays;
import java.util.Scanner;

public class RotateArrayRight {
	
	public static int[] rotateRight(int[] array, int n) {
		
		int len = array.length;
		int[] newArray = new int[len];
		for(int j=0;j<n;j++) {
			for(int i=0;i<len;i++ ) {
				if(i==0) {
					newArray[i] = array[len-1];
				} else {
					newArray[i] = array[i-1];
				}
			}
			for(int i=0;i<len;i++) {
				array[i] = newArray[i];
			}
		}
		return array;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter the array\n");
		Scanner sc = new Scanner(System.in);
		String arr = sc.next();
		String[] parts = arr.split("#");
		String[] arrayStr = parts[0].split(",");
		int n = Integer.parseInt(parts[1]);
		sc.close();
		int[] array = new int[arrayStr.length];
		for(int i=0; i<arrayStr.length;i++) {
			array[i] = Integer.parseInt(arrayStr[i]);
		}
		System.out.println(Arrays.toString(array));
		System.out.println(Arrays.toString(RotateArrayRight.rotateRight(array,n)));
	}

}
