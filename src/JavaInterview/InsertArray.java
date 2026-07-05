package JavaInterview;

import java.util.Arrays;
import java.util.Scanner;

public class InsertArray {
	
public static String insertNum(int num, int index, byte[] ar) {
		
	byte[] newArray = new byte[ar.length+1];
	for(int i=0;i<newArray.length;i++) {
		if(i<index) {
			newArray[i]= ar[i];
		}
		else if(i==index) {
			newArray[i]=(byte) num;
		}
		else {
			newArray[i]=ar[i-1];
		}
	}
	return Arrays.toString(newArray);	
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter the element # Index # Array\n");
		Scanner sc = new Scanner(System.in);
		String num = sc.next();
		sc.close();
		String[] parts = num.split("#");
		int element = Integer.parseInt(parts[0]);
		int index = Integer.parseInt(parts[1]);
		String array = parts[2];
		String[] splittedArray = array.split(",");
		byte [] ar = new byte[splittedArray.length];
		for(int i=0;i<splittedArray.length;i++) {
			ar[i] = Byte.parseByte(splittedArray[i]);
		}
		System.out.println("The Array is: "+insertNum(element,index,ar  )+"\n");
		
		
	}

}
