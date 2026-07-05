package JavaInterview;

import java.util.Arrays;
import java.util.Scanner;

public class insertArrayIndex {
	
	public static int[]insertArray(int[] array, int element, int index){
		
		int[] newArray = new int[array.length+1];
		for(int i=0; i<newArray.length;i++) {
			
			if(i<index) {
				newArray[i] = array[i];
			}
			else if(i==index) {
				newArray[i] = element;
			} else {
				newArray[i] = array[i-1];
			}
		}
		return newArray;
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter the array # element #index\n");
		Scanner sc = new Scanner(System.in);
		String str = sc.next();
		sc.close();
		String[] splittedStr = str.split("#");
		String[] arrStr = splittedStr[0].split(",");
		int element = Integer.parseInt(splittedStr[1]);
		int index = Integer.parseInt(splittedStr[2]);
		
		int[] array = new int[arrStr.length];
		for(int i=0; i<arrStr.length;i++) {
			array[i]= Integer.parseInt(arrStr[i]);
		}
		System.out.println("The array is: "+Arrays.toString(array));
		System.out.println("The new array is: "+Arrays.toString(insertArrayIndex.insertArray(array, element, index)));
	}

}
