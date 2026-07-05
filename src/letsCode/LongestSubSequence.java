package letsCode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class LongestSubSequence {
	
	public static void longestSubSeq(int[] array) {
		
		List<Integer> list = new ArrayList<>();
		for(int i=0;i<array.length;i=i+2) {
			list.add(array[i]);
		}
		
		// Convert set back to array
		int[] result = new int[list.size()];
        for (int i = 0; i < list.size(); i++) {
            result[i] = list.get(i);
        }

		System.out.println(Arrays.toString(result));
		System.out.println("Length: "+result.length);
		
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
		LongestSubSequence.longestSubSeq(array);
	}

}
