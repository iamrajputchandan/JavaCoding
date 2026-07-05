package JavaInterview;

public class CheckOnlyDigit {

    public static void main(String[] args) {
        String str = "12c45";
        boolean isDigitOnly = true;

        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) < '0' || str.charAt(i) > '9') {
                isDigitOnly = false;
                break;
            }
        }

        if (isDigitOnly) {
            System.out.println("Only digits");
        } else {
            System.out.println("Non digit found");
        }
    }
}