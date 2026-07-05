package JavaInterview;

public class TextTransform {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "My name is so and so";
		//expected is {My-name-is-so-and-so}
		
		String newStr = str.replaceAll(" ", "-");
		System.out.print("{"+newStr+"}");
	}

}
