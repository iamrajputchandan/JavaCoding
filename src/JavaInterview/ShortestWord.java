package JavaInterview;

public class ShortestWord {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String sentence = "Ice love my India and it is beautiful and nice";
		String splittedStr[] = sentence.split(" ");
		int min =99;
		String minStr ="";
		for(int i=0; i<splittedStr.length; i++) {
			if(splittedStr[i].length()<min) {
				min = splittedStr[i].length();
				minStr = splittedStr[i];
			}
		}
		System.out.println(minStr);

	}

}
