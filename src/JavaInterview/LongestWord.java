package JavaInterview;

public class LongestWord {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String sentence = "I love my India and it is beautiful and nice";
		String splittedStr[] = sentence.split(" ");
		int max =0;
		String maxStr ="";
		for(int i=0; i<splittedStr.length; i++) {
			if(splittedStr[i].length()>max) {
				max = splittedStr[i].length();
				maxStr = splittedStr[i];
			}
		}
		System.out.println(maxStr);

	}

}
