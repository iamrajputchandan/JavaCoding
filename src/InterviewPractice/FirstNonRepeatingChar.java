package InterviewPractice;

public class FirstNonRepeatingChar {

	public static void main(String[] args) {

        String ch = "aabccd";

        for (int i = 0; i < ch.length(); i++) {

            boolean isUnique = true;

            for (int j = 0; j < ch.length(); j++) {

                if (i != j && ch.charAt(i) == ch.charAt(j)) {
                    isUnique = false;
                    break;
                }
            }

            if (isUnique) {
                System.out.println(ch.charAt(i));
                break; // first non-repeating
            }
        }
    }
}
