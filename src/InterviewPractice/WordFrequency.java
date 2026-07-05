package InterviewPractice;

public class WordFrequency {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String input = "hello world hello java is my favorite language java is great and java is good";
		String word = "java";
		int count=0;
		String inputStr[] = input.split(" ");
		for(int i=0; i<inputStr.length; i++) {
			if(inputStr[i].equals(word)) {
				count++;
			}
		}
		System.out.println(count);

	}

}
