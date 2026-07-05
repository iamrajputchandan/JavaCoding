package InterviewPractice;

public class DecodeString {
    public static void main(String[] args) {
        String input = "A1n2ki2a0aa1";
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);

            // Check if next character is a digit
            if (i + 1 < input.length() && Character.isDigit(input.charAt(i + 1))) {
                int count = input.charAt(i + 1) - '0';

                for (int j = 0; j < count; j++) {
                    result.append(ch);
                }
                i++; // skip digit
            } else {
                result.append(ch);
            }
        }

        System.out.println(result.toString());
    }
}