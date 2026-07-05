package letsCode;

import java.util.Scanner;

public class LinearSearch {
	
	public static boolean searchNum(int num, int search, String[] str) {
		
		boolean ispresent = false;
		int count =0;
		
		for(int i=0;i<num;i++) {
			if(Integer.parseInt(str[i])==search) {
				ispresent = true;
				count++;
			}
		}
		System.out.println("The count is: "+count);
		return ispresent;
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter the numbers of elements # Number to be searched # Array\n");
		Scanner sc = new Scanner(System.in);
		String num = sc.next();
		sc.close();
		String[] parts = num.split("#");
		int arrayCount = Integer.parseInt(parts[0]);
		int numSearch = Integer.parseInt(parts[1]);
		String array = parts[2];
		String[] splittedArray = array.split(",");
		System.out.println("The search is: "+searchNum(arrayCount,numSearch,splittedArray  )+"\n");
		
		
	}

}
