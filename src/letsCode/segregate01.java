package letsCode;

import java.util.Arrays;
import java.util.Scanner;

public class segregate01 {
	
	 public static byte[] rearrangeArray(byte[] numbers){
	        byte[] arrangedNumbers = numbers;
	        int leftIndex = 0;
	        byte temp;
	        for (int i=0;i<numbers.length; i++){
	            if (arrangedNumbers[i] == 1) {
	                    temp = arrangedNumbers[leftIndex];
	                    arrangedNumbers[leftIndex] = arrangedNumbers[i];
	                    arrangedNumbers[i] = temp;

	                    leftIndex += 1;
	            }
	        }
	         
	        return arrangedNumbers;
	    }

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
        String inputString = in.nextLine();
        in.close();
        String[] splitArray = inputString.split(",");
        byte[] numbers = new byte [splitArray.length];
        for ( int i =0;i<splitArray.length;i++){
            numbers[i] = Byte.parseByte(splitArray[i]);
        }
        System.out.println(Arrays.toString(numbers));
        System.out.println(Arrays.toString(segregate01.rearrangeArray(numbers)));
    }
}
