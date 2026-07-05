package JavaInterview;

import java.util.Scanner;

public class WordOccurenceCount {
	
	public static void occurenceCount(String[] str) {
		
		for(int i=0; i<str.length;i++) {
			
		if (str[i].equals("0")) // skip already counted words
              continue;
			
			int count=1;
			for(int j=i+1; j<str.length;j++) {
				if(str[i].equals(str[j])) {
					count++;
					str[j] = "0"; // mark as counted
				}
			}
			System.out.println(str[i] + " : " + count);
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter the sentence\n");
		Scanner sc = new Scanner(System.in);
		String arr = sc.nextLine();
		sc.close();
		String[] str = arr.split(" ");
		WordOccurenceCount.occurenceCount(str);
				

	}

}
